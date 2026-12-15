
import { useState, useEffect } from 'react';import './App.css';
import MonacoEditor from './components/MonacoPythonEditor';
import MetricsChart from './components/MetricsChart';
import DataPanel from './components/DataPanel';

const metricData = [
  {
    title: 'Total Runs',
    value: '128',
    icon: '▶',
    description: 'Total program runs',
    color: 'purple'
  },
  {
    title: 'Success Rate',
    value: '96.8%',
    icon: '✓',
    description: 'Successful executions',
    color: 'green'
  },
  {
    title: 'Avg. Runtime',
    value: '0.42s',
    icon: '◷',
    description: 'Average execution time',
    color: 'orange'
  },
  {
    title: 'Languages',
    value: '4',
    icon: '</>',
    description: 'Supported languages',
    color: 'blue'
  }
];
function App() {
  const [chartData, setChartData] = useState([
  { language: 'Python', time: 0.42 },
  { language: 'Java', time: 0.65 },
  { language: 'JavaScript', time: 0.31 },
  { language: 'C', time: 0.25 }
]);
  const [activeLang, setActiveLang] = useState('python');
  const [liveMetrics, setLiveMetrics] = useState({
  totalRuns: 128,
  successRate: 96.8,
  avgRuntime: 0.42
});

  const [languageNames, setLanguageNames] = useState({
    python: 'Python',
    java: 'Java',
    javascript: 'JavaScript',
    c: 'C'
  });

  const [running, setRunning] = useState(false);
  const [status, setStatus] = useState('Ready');
  const [output, setOutput] = useState('');
  const [jsonInput, setJsonInput] = useState('{\n  "name": "PolyglotMesh"\n}');
  const [showErrorDetails, setShowErrorDetails] = useState(false);
  const [errorDetails, setErrorDetails] = useState('');

  const defaultCode = {
    python: `def greet(name):
    print("Hello, " + name)

greet("PolyglotMesh")`,

    java: `public class Main {
    public static void main(String[] args) {
        System.out.println("Hello PolyglotMesh");
    }
}`,

    javascript: `function greet(name) {
    console.log("Hello, " + name);
}

greet("PolyglotMesh");`,

    c: `#include <stdio.h>

int main() {
    printf("Hello PolyglotMesh");
    return 0;
}`
  };

  const [pythonCode, setPythonCode] = useState(defaultCode.python);
  const [javaCode, setJavaCode] = useState(defaultCode.java);
  const [jsCode, setJsCode] = useState(defaultCode.javascript);
  const [cCode, setCCode] = useState(defaultCode.c);

const [savedScripts, setSavedScripts] = useState(() => {
  try {
    return JSON.parse(
      localStorage.getItem('polyglotmesh-saved-scripts')
    ) || [];
  } catch {
    return [];
  }
});
const [searchScript, setSearchScript] = useState('');

useEffect(() => {
  localStorage.setItem(
    'polyglotmesh-saved-scripts',
    JSON.stringify(savedScripts)
  );
}, [savedScripts]);
  useEffect(() => {
  const intervalId = setInterval(() => {

    setLiveMetrics((prev) => ({
      totalRuns: prev.totalRuns + Math.floor(Math.random() * 3) + 1,
      successRate: Number((95 + Math.random() * 4).toFixed(1)),
      avgRuntime: Number((0.3 + Math.random() * 0.4).toFixed(2))
    }));

    setChartData([
      { language: 'Python', time: Number((0.3 + Math.random() * 0.4).toFixed(2)) },
      { language: 'Java', time: Number((0.4 + Math.random() * 0.4).toFixed(2)) },
      { language: 'JavaScript', time: Number((0.2 + Math.random() * 0.4).toFixed(2)) },
      { language: 'C', time: Number((0.2 + Math.random() * 0.3).toFixed(2)) }
    ]);

  }, 5000);

  return () => clearInterval(intervalId);
}, []);

  const getCode = () => {
    switch (activeLang) {
      case 'java': return javaCode;
      case 'javascript': return jsCode;
      case 'c': return cCode;
      default: return pythonCode;
    }
  };

  const setCode = (value) => {
    switch (activeLang) {
      case 'java':
        setJavaCode(value);
        break;
      case 'javascript':
        setJsCode(value);
        break;
      case 'c':
        setCCode(value);
        break;
      default:
        setPythonCode(value);
    }
  };
  const saveScript = () => {
  const scriptName = prompt('Enter a name for this script:');

  if (!scriptName || !scriptName.trim()) return;

  const newScript = {
    id: Date.now(),
    name: scriptName.trim(),
    language: activeLang,
    code: getCode()
  };

  setSavedScripts((prev) => [...prev, newScript]);

  alert('Script saved successfully!');
};
const loadScript = (script) => {
  alert("Load button clicked!");
  setActiveLang(script.language);

  switch (script.language) {
    case 'java':
      setJavaCode(script.code);
      break;
    case 'javascript':
      setJsCode(script.code);
      break;
    case 'c':
      setCCode(script.code);
      break;
    default:
      setPythonCode(script.code);
  }
};
const deleteScript = (id) => {
  setSavedScripts((prev) =>
    prev.filter((script) => script.id !== id)
  );
};

  const renameTab = () => {
    const newName = prompt('Enter new tab name:');

    if (newName && newName.trim()) {
      setLanguageNames({
        ...languageNames,
        [activeLang]: newName.trim()
      });
    }
  };

  // Reset current language code
  const resetCode = () => {
    const confirmed = window.confirm(
      `Are you sure you want to reset ${languageNames[activeLang]} code?`
    );

    if (!confirmed) return;

    setCode(defaultCode[activeLang]);
    setOutput('');
    setErrorDetails('');
    setShowErrorDetails(false);
    setStatus('Ready');
  };

  // Download current language code
  const downloadCode = () => {
    const extensions = {
      python: 'py',
      java: 'java',
      javascript: 'js',
      c: 'c'
    };

    const code = getCode();
    const extension = extensions[activeLang];

    const blob = new Blob([code], {
      type: 'text/plain;charset=utf-8'
    });

    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');

    link.href = url;
    link.download = `main.${extension}`;

    document.body.appendChild(link);
    link.click();

    document.body.removeChild(link);
    URL.revokeObjectURL(url);
  };

  // Download console output as a text file
  const downloadOutput = () => {
    if (!output) return;

    const blob = new Blob([output], {
      type: 'text/plain;charset=utf-8'
    });

    const url = URL.createObjectURL(blob);
    const link = document.createElement('a');

    link.href = url;
    link.download = 'output.txt';

    document.body.appendChild(link);
    link.click();

    document.body.removeChild(link);
    URL.revokeObjectURL(url);
  };

  // Copy console output
  const copyOutput = async () => {
    if (!output) return;

    try {
      await navigator.clipboard.writeText(output);
      alert('Output copied successfully!');
    } catch (error) {
      alert('Unable to copy output.');
    }
  };

  const runCode = () => {
    const code = getCode();

    if (!code.trim()) {
      setOutput('Please enter code before running.');
      setStatus('Error');
      return;
    }

    let parsedInput;

    try {
      parsedInput = JSON.parse(jsonInput);
    } catch (error) {
      setOutput('Invalid JSON: ' + error.message);
      setStatus('Error');
      return;
    }

    setRunning(true);
    setStatus('Running');
    setErrorDetails('');
    setShowErrorDetails(false);
    setOutput('');

    setTimeout(() => {
      try {
        let result;

        switch (activeLang) {
          case 'java':
            result = `${languageNames[activeLang]} output:\nHello PolyglotMesh`;
            break;
          case 'javascript':
            result = `${languageNames[activeLang]} output:\nHello, PolyglotMesh`;
            break;
          case 'c':
            result = `${languageNames[activeLang]} output:\nHello PolyglotMesh`;
            break;
          default:
            result = `${languageNames[activeLang]} output:\nHello, PolyglotMesh`;
        }

        setOutput(
          result + '\n\nJSON Input: ' +
          JSON.stringify(parsedInput, null, 2)
        );

        setStatus('Ready');
      } catch (err) {
        setStatus('Error');
        setErrorDetails(err.stack || err.message);
        setShowErrorDetails(true);
        setOutput(`Error: ${err.message}`);
      } finally {
        setRunning(false);
      }
    }, 1000);
  };

  return (
    <div className="app-container">
      <DataPanel />
      <section className="metrics-section">
  <div className="metrics-heading">
    <h2>Performance Overview</h2>
    <p>Monitor your code execution metrics</p>
  </div>

  <div className="metrics-grid">
    {metricData.map((metric) => (
      <div className={`metric-card ${metric.color}`} key={metric.title}>
        <div className="metric-card-top">
          <span className="metric-icon">{metric.icon}</span>
        </div>

        <h3>
  {metric.title === 'Total Runs'
    ? liveMetrics.totalRuns
    : metric.title === 'Success Rate'
    ? `${liveMetrics.successRate}%`
    : metric.title === 'Avg. Runtime'
    ? `${liveMetrics.avgRuntime}s`
    : metric.value}
</h3>
        <h4>{metric.title}</h4>
        <p>{metric.description}</p>
      </div>
    ))}
  </div>
</section>
     <MetricsChart chartData={chartData} />

      <header className="app-header">
        <div className="brand">
          <div className="brand-icon">PM</div>
          <div>
            <h1>PolyglotMesh</h1>
            <p>Multi-Language Code Editor</p>
          </div>
        </div>

        <div className="header-tag">
          <span className="online-dot"></span>
          Frontend Demo
        </div>
      </header>
       <section className="saved-scripts-panel">
  <div className="saved-scripts-heading">
    <div>
      <h2>Saved Scripts</h2>
      <p>Save and load your code snippets</p>
    </div>

    <button className="save-script-button" onClick={saveScript}>
      + Save Script
    </button>
    <input
  type="text"
  placeholder="Search saved scripts..."
  value={searchScript}
  onChange={(e) => setSearchScript(e.target.value)}
  className="search-scripts-input"
/>
{searchScript && (
  <button
    type="button"
    onClick={() => setSearchScript('')}
    className="clear-search-button"
  >
    Clear
  </button>
)}
  </div>

  {savedScripts.length === 0 ? (
    <p className="empty-scripts">
      No saved scripts yet. Save your first script!
    </p>
  ) : (
    <div className="saved-scripts-list">
      {savedScripts
  .filter((script) =>
    script.name.toLowerCase().includes(searchScript.toLowerCase())
  )
  .map((script) => (
        <div className="saved-script-item" key={script.id}>
          <button
            className="load-script-button"
            onClick={() => loadScript(script)}
          >
            <strong>{script.name}</strong>
            <span>
              {languageNames[script.language] || script.language}
            </span>
          </button>

          <button
            className="delete-script-button"
            onClick={() => deleteScript(script.id)}
          >
            Delete
          </button>
        </div>
      ))}
    </div>
  )}
</section>
      <main className="workspace">

        <section className="editor-panel">

          <div className="panel-top">
            <div>
              <h2>Code Editor</h2>
              <p>Write and manage your code</p>
            </div>

            <div className={`status-badge ${status.toLowerCase()}`}>
              <span className="status-dot"></span>
              {status}
            </div>
          </div>

          <div className="demo-message">
            <span>ⓘ</span>
            Backend is not connected yet. Running in Demo Mode.
          </div>

          <div className="editor-toolbar">
            <div className="tabs">
              {['python', 'java', 'javascript', 'c'].map((lang) => (
                <button
                  key={lang}
                  className={`tab-button ${activeLang === lang ? 'active' : ''}`}
                  onClick={() => setActiveLang(lang)}
                >
                  {languageNames[lang]}
                </button>
              ))}
            </div>

            <button className="rename-button" onClick={renameTab}>
              ✎ Rename Tab
            </button>
          </div>

          <div className="monaco-wrapper">
            <MonacoEditor
        key={activeLang}
        language={activeLang}
        code={getCode()}
        onChange={setCode}
        />
          </div>

          <div className="editor-footer">
            <span>Editing: {languageNames[activeLang]}</span>

            <div style={{ display: 'flex', gap: '8px' }}>
              <button
                className="clear-button"
                onClick={downloadCode}
                disabled={running}
              >
                ↓ Download Code
              </button>

              <button
                className="clear-button"
                onClick={resetCode}
                disabled={running}
              >
                ↺ Reset Code
              </button>

              <button
                className="run-button"
                onClick={runCode}
                disabled={running}
              >
                {running ? '◌ Running...' : '▶ Run Code'}
              </button>
            </div>
          </div>

        </section>

        <aside className="console-panel">

          <div className="panel-top">
            <div>
              <h2>Console Output</h2>
              <p>View your program output</p>
            </div>
            <span className="console-icon">⌘</span>
          </div>

          <div className="language-info">
            <span className="language-indicator"></span>
            Active Language: <strong>{languageNames[activeLang]}</strong>
          </div>

          <div className="section-heading">
            <h3>JSON Input</h3>
            <span>INPUT</span>
          </div>

          <textarea
            className="json-input"
            value={jsonInput}
            onChange={(e) => setJsonInput(e.target.value)}
            placeholder="Enter JSON input here..."
            rows={6}
          />

          <div className="output-heading">
            <h3>Program Output</h3>

            <div style={{ display: 'flex', gap: '8px' }}>
              <button
                className="clear-button"
                onClick={copyOutput}
                disabled={!output || running}
              >
                Copy Output
              </button>

              <button
                className="clear-button"
                onClick={downloadOutput}
                disabled={!output || running}
              >
                ↓ Download Output
              </button>

              <button
                className="clear-button"
                onClick={() => setOutput('')}
                disabled={running}
              >
                Clear
              </button>
            </div>
          </div>

          <div className={`console-output ${output ? 'has-output' : ''}`}>
            {output || 'Your output will appear here after running the code.'}
          </div>

          {errorDetails && (
            <div className="error-details">
              <button
                className="error-toggle"
                onClick={() => setShowErrorDetails(!showErrorDetails)}
              >
                {showErrorDetails ? 'Hide Error Details −' : 'Show Error Details +'}
              </button>

              {showErrorDetails && (
                <pre>{errorDetails}</pre>
              )}
            </div>
          )}

          <div className="console-footer">
            <span className="online-dot"></span>
            Demo Environment
          </div>

        </aside>

      </main>

      <footer className="app-footer">
        <span>PolyglotMesh</span>
        <span>Multi-Language Development Workspace</span>
      </footer>

    </div>
  );
}

export default App;
