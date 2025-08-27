import React, { useState } from "react";

function App() {
  const [from, setFrom] = useState("");
  const [to, setTo] = useState("");
  const [type, setType] = useState("cost");
  const [result, setResult] = useState([]);

  const findPath = async () => {
    const res = await fetch(
      `http://localhost:8080/api/path?from=${from}&to=${to}&type=${type}`
    );
    const data = await res.json();
    setResult(data);
  };

  return (
    <div style={{padding: '30px', maxWidth: 400, margin: '0 auto'}}>
      <h2>Travel Route Finder</h2>
      <input placeholder="From" value={from} onChange={e => setFrom(e.target.value)} style={{width: '100%', marginBottom: 10}} /><br/>
      <input placeholder="To" value={to} onChange={e => setTo(e.target.value)} style={{width: '100%', marginBottom: 10}} /><br/>
      <select value={type} onChange={e => setType(e.target.value)} style={{width: '100%', marginBottom: 10}}>
        <option value="cost">Cheapest</option>
        <option value="time">Fastest</option>
      </select>
      <br/>
      <button onClick={findPath} style={{width: '100%', padding: 10}}>Find</button>
      {result.length > 0 && (
        <div>
          <h4>Path:</h4>
          {result.map((step, idx) => (
            <div key={idx}>
              <span>
                {step.source} → {step.destination} ({step.mode}) - ₹{step.cost} ({step.time} hrs)
              </span>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

export default App;
