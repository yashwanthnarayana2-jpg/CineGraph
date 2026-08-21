import React, { useState } from "react";

function Recommendations({ userId }) {
  const [movies, setMovies] = useState([]);

  const fetchRecommendations = async () => {
    const res = await fetch(`http://localhost:8080/api/movies/recommendations/${userId}`);
    const data = await res.json();
    setMovies(data);
  };

  return (
    <div>
      <button onClick={fetchRecommendations}>Get Recommendations</button>
      <ul>
        {movies.map((m, idx) => (
          <li key={idx}>{m.title}</li>
        ))}
      </ul>
    </div>
  );
}

export default Recommendations;
