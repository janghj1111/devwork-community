import { useState, useEffect } from 'react';

const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:9180';

export default function App() {
  const [health, setHealth] = useState(null);
  const [error, setError] = useState(null);

  useEffect(() => {
    fetch(`${API_URL}/health`)
      .then((res) => res.json())
      .then(setHealth)
      .catch((e) => setError(e.message));
  }, []);

  return (
    <div className="app">
      <h1>Devwork Community</h1>
      <p className="sub">2단계: 기본 구조 적용 완료</p>
      <section className="status">
        {health && (
          <pre>{JSON.stringify(health, null, 2)}</pre>
        )}
        {error && <p className="error">API 연결 실패: {error}</p>}
      </section>
    </div>
  );
}
