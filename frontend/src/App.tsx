import { StandingsTable } from './components/StandingsTable';
import { PointsChart } from './components/PointsChart';
import { useGames } from './hooks/useGames';

function App() {
  const { games, loading } = useGames('PIT');

  return (
    <div className="dashboard">
      <header>
        <img 
          src="https://a.espncdn.com/i/teamlogos/nfl/500/pit.png" 
          alt="Steelers Logo" 
          className="logo"
        />
        <h1>Steelers Intelligence Platform</h1>
      </header>

      <div className="grid">
        <div className="card">
          <h2>AFC North Standings (2024)</h2>
          <StandingsTable />
        </div>

        <div className="card">
          <h2>Points per Game</h2>
          {loading ? (
            <div>Loading chart...</div>
          ) : (
            <PointsChart games={games} />
          )}
        </div>
      </div>
    </div>
  );
}

export default App;
