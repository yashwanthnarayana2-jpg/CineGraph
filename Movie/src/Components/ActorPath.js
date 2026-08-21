import React, { useState } from "react";

function ActorPath({ userId }) {
  const [path, setPath] = useState([]);

  const fetchActorPath = async () => {
    const res = await fetch(`http://localhost:8080/api/movies/actor-path/${userId}`);
    const data = await res.json();
    setPath(data);
  };

  return (
    <div>
      <button onClick={fetchActorPath}>Get Actor Path</button>
      <ul>
        {path.map((p, idx) => (
          <li key={idx}>{p.title} (Actor: {p.actor})</li>
        ))}
      </ul>
    </div>
  );
}

export default ActorPath;
