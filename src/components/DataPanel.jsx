
import React, { useState } from 'react';

function DataPanel() {
  const [activeCollection, setActiveCollection] = useState('Users');

  const collections = {
    Users: [
      { id: 1, name: 'Aastha', role: 'Developer', status: 'Active' },
      { id: 2, name: 'Rahul', role: 'Designer', status: 'Active' },
      { id: 3, name: 'Priya', role: 'Tester', status: 'Inactive' }
    ],
    Projects: [
      { id: 1, name: 'PolyglotMesh', type: 'Frontend', status: 'Active' },
      { id: 2, name: 'Dashboard', type: 'Web App', status: 'Completed' }
    ],
    Scripts: [
      { id: 1, name: 'main.py', language: 'Python', status: 'Saved' },
      { id: 2, name: 'app.js', language: 'JavaScript', status: 'Saved' }
    ]
  };

  const documents = collections[activeCollection];

  return (
    <section className="data-panel">
      <div className="data-panel-heading">
        <div>
          <h2>Data Explorer</h2>
          <p>Browse collections and sample documents</p>
        </div>

        <span className="data-count">
          {Object.keys(collections).length} Collections
        </span>
      </div>

      <div className="data-layout">
        <div className="collection-list">
          <h3>Collections</h3>

          {Object.keys(collections).map((collection) => (
            <button
              key={collection}
              className={`collection-item ${
                activeCollection === collection ? 'active' : ''
              }`}
              onClick={() => setActiveCollection(collection)}
            >
              <span>▤</span>
              {collection}
              <span className="collection-count">
                {collections[collection].length}
              </span>
            </button>
          ))}
        </div>

        <div className="document-list">
          <div className="document-heading">
            <h3>{activeCollection} Documents</h3>
            <span>{documents.length} Records</span>
          </div>

          <div className="document-table-wrapper">
            <table className="document-table">
              <thead>
                <tr>
                  {Object.keys(documents[0]).map((key) => (
                    <th key={key}>{key}</th>
                  ))}
                </tr>
              </thead>

              <tbody>
                {documents.map((document) => (
                  <tr key={document.id}>
                    {Object.values(document).map((value, index) => (
                      <td key={index}>{String(value)}</td>
                    ))}
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </section>
  );
}

export default DataPanel;
