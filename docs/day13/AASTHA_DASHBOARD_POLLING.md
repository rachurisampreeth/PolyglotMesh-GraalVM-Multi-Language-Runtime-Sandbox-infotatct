# Day 13 - Aastha
## Automatic Metrics Dashboard Refresh

### Objective
Keep the React performance dashboard updated without
requiring users to refresh the browser manually.

### Activities
- Integrated periodic API polling into the dashboard.
- Used React lifecycle handling for polling setup.
- Refreshed execution metrics and history.
- Supported continued use of the interface during polling.
- Considered backend connectivity and error handling.

### Implementation Approach
React useEffect establishes a periodic refresh interval.

The application requests updated data from the backend.

The interval is cleaned up when the relevant component
is unmounted.

### Refresh Interval
Approximately 5 seconds.

### Expected Behavior
After a new execution, the dashboard displays updated
metrics without a full page reload.

### Scope
Day 13 focuses on polling and automatic refresh.
