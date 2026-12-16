# PolyglotMesh API Contracts (v1.0)

Base URL: `http://localhost:7071`. JSON request/response, CORS allowed for React on port 7070. Single-mode execution supports Python, JavaScript and standalone Java. Java requires a local Docker Linux engine and the pre-pulled Java 21 runner image.

## Execution / sandbox

`POST /api/execute`:

```json
{"mode":"single","language":"python","code":"print('Hi')\nresult=1+2","input":{"name":"Lab"}}
```

Modes: `single`, `audit` (mutate the **same Java HashMap** from Python), `pipeline` (Java MongoMock product -> GraalPy price -> GraalJS stock validation). In pipeline mode, optional `pythonCode`/`javascriptCode` override the default guest scripts, `input` supplies `productId`, `quantity`, `discountPercent`.

For Java use `"language":"java"` with a complete source file. A top-level type must expose `public static void main(String[] args)` (or varargs). Declaration order is irrelevant; if several types expose main, `Main` takes priority, otherwise an ambiguity error is returned. Optional `input.stdin` is a string (max 16 KiB UTF-8) read via `System.in`; other JSON keys are ignored in Java single mode. Java stdout and stderr share `output`; `result` is null. Compilation and runtime failures use `ERROR` and console diagnostics. Java does not receive the GraalVM `db` or `input` proxies. `GET /api/health` advertises Java support, not Docker readiness.

### Interactive workflows (Custom Mode)

The existing `audit`, `pipeline` and `/api/audit` demonstrations remain unchanged in purpose. The existing `POST /api/execute` also accepts:

- `audit-custom`: `input` is a JSON object supporting nested objects and arrays, finite numbers, booleans, null and strings up to 16,384 UTF-16 code units. Keys remain strings of 1–80 UTF-16 code units. Across the entire tree, map entries and array elements together are limited to 1,000, container depth to 10 (root is level 1), and compact JSON size to 1 MiB (conservative UTF-8 accounting). The same bounds apply to guest mutations. Existing nested containers are shared live through guarded proxies; newly assigned guest containers are converted into bounded Java trees, without retaining guest references. Before/after snapshots are independent. `pythonCode` mutates `audit`, the actual request-local Java map. The result includes `before`, `after`, `sameJavaMap`, and `serializedBetweenLanguages`. JSON is used for HTTP input/output, not for transferring the shared map between Java and Python. Failed executions do not publish partial map state.
- `pipeline-custom`: `input` supplies `productId`, `quantity` and `discountPercent`. `pythonCode` reads `input["basePrice"]`, `input["quantity"]`, `input["discountPercent"]` and assigns numeric `result`. Java checks that the price is finite, nonnegative, at most 1e12 and has at most two decimal places; unlike Demo Mode, it does not require the original discount formula. `javascriptCode` reads `input.stock`, `input.quantity`, `input.finalPrice` and assigns boolean `result`. Java independently checks stock, so `approved` requires both the guest rule and sufficient stock. A rejected purchase is a successful execution with `approved: false`. The four execution steps are Java lookup, Python, Java price check and JavaScript (later steps are skipped after failure).

Both modes reuse the existing restricted guest contexts, code/output/statement/time limits and execution logging. The per-guest timeout applies separately to Python and JavaScript. No actual purchase or database write occurs. Custom modes are intended only for the local runtime, not arbitrary public users.

Response fields:

```json
{
 "id":"<uuid>","status":"OK","mode":"single","language":"python",
 "output":"Hi\n","result":3,"error":"","stack":[],
 "steps":[{"language":"python","status":"OK","result":3,"elapsedMs":10}],
 "elapsedMs":15,"timestamp":"<UTC instant>"
}
```

Statuses (uppercase): `OK`, `ERROR`, `TIMEOUT`, `SANDBOX_VIOLATION`. The sandbox may classify some restricted operations as `ERROR` when a guest runtime raises its own permission-related exception; **blocked execution**, not a particular label, is the primary security assertion. `TIMEOUT` also covers statement-limit exhaustion. `input` and `db` are limited guest proxies, not unrestricted Java host objects. `db.find('products')`/`db.find('orders')` reads mock collections.

`POST /api/audit` runs the HashMap audit and logs the result (alias for `/api/execute` with `mode=audit`).

`GET /api/health` -> `{ "status":"UP",... }`.

`GET /api/templates` -> list of `{id,title,language,code}`.

## History / metrics

`GET /api/history?limit=20` -> recent execution log array (H2-backed).

`GET /api/metrics` -> `{sampleSize,successes,failures,successRate,averageMs,recent}` from last 100 executions.

`GET /api/metrics/history` -> last 100 persisted comparison results.

`POST /api/compare-metrics`:

```json
{"pricing":{"productId":"p2","quantity":2,"discountPercent":10},"iterations":10}
```

Returns `{id,result:{graalvmPrice,restPrice},equalResults,metrics:[{adapter,measurementType,averageMs,minMs,maxMs,sampleMs}],caveat,timestamp}`. The mock REST endpoint calculates the **same pricing formula** as the GraalPy path but includes configurable artificial HTTP delay. Its output is an illustrative comparison, **not a scientific benchmark**.

`POST /mock/price` takes a bare pricing request and responds `{productId,unitPrice,quantity,discountPercent,total,implementation}`; artificial delay defaults to 40ms.

## Data (read-only)

`GET /api/data/collections` -> `["products","orders"]` in unspecified order.

`GET /api/data/products`, `GET /api/data/orders` -> sample JSON documents.

`POST /api/data/query`: `{ "collection":"products", "filter":{"id":"p2"} }` -> matching list. At most three exact-match filter keys; unknown collection -> HTTP 400.

## Snippet CRUD (H2)

`GET /api/snippets` -> snippets ordered newest first.

`POST /api/snippets` -> HTTP 201 with `{id,title,language,code,version,updatedAt}`. Body `{ "title":"Greeting", "language":"python", "code":"print(1)" }`.

`PUT /api/snippets/{id}` -> updated object, requires `expectedVersion` equal to stored version. Mismatch -> HTTP 409, missing -> HTTP 404.

`DELETE /api/snippets/{id}` -> HTTP 204, missing -> HTTP 404.

Errors: input validation -> HTTP 400 `{error:"..."}`; other server errors -> HTTP 500 with generic message; guest code errors are encoded in a **HTTP 200** execution response with `status` and guest stack to avoid crashing UI.

## Resource defaults

`EXECUTION_TIMEOUT_MS=30000`, `STATEMENT_LIMIT=100000`, `OUTPUT_LIMIT=32768`, `CODE_LIMIT=16000`, `MAX_WORKERS=4`, `MAX_QUEUE=16`. Restricted Java host lookup, filesystem, subprocesses, OS threads, native access, and host access. **A JVM context is not a production isolation boundary**; see SECURITY.md.
