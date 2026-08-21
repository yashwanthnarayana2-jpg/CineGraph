import React, { useState } from "react";

function App() {
  const [userId, setUserId] = useState("");
  const [recommendations, setRecommendations] = useState([]);
  const [actorPath, setActorPath] = useState([]);

  const fetchRecommendations = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/movies/recommendations/${userId}`);
      const data = await res.json();
      setRecommendations(data);
    } catch (err) {
      console.error("Error fetching recommendations:", err);
    }
  };

  const fetchActorPath = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/movies/actor-path/${userId}`);
      const data = await res.json();
      setActorPath(data);
    } catch (err) {
      console.error("Error fetching actor path:", err);
    }
  };

  return (
    <div style={{ maxWidth: "600px", margin: "auto", padding: "20px" }}>
      <h2>Movie Recommendations</h2>
      <input
        type="text"
        placeholder="Enter User ID"
        value={userId}
        onChange={e => setUserId(e.target.value)}
        style={{ marginRight: "10px" }}
      />
      <button onClick={fetchRecommendations}>Get Recommendations</button>
      <button onClick={fetchActorPath} style={{ marginLeft: "10px" }}>
        Get Actor Path
      </button>

      <h3>Recommendations</h3>
      <ul>
        {recommendations.map((rec, idx) => (
          <li key={idx}>{rec.title}</li>
        ))}
      </ul>

      <h3>Actor Path</h3>
      <ul>
        {actorPath.map((rec, idx) => (
          <li key={idx}>{rec.title} (Actor: {rec.actor})</li>
        ))}
      </ul>
    </div>
  );
}

export default App;
