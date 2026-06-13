import { useState } from "react";
import { useTeams, TeamPerformance } from "../hooks/useTeams";

type SortKey = "wins" | "losses" | "pointsFor" | "pointDiff";

export const StandingsTable = () => {
  const { standings, loading } = useTeams();
  const [sortKey, setSortKey] = useState<SortKey>("wins");
  const [sortDir, setSortDir] = useState<"asc" | "desc">("desc");

  const sorted = [...(standings || [])].sort((a: TeamPerformance, b: TeamPerformance) =>
    sortDir === "desc" ? b[sortKey] - a[sortKey] : a[sortKey] - b[sortKey]
  );

  const handleSort = (key: SortKey) => {
    if (key === sortKey) {
      setSortDir(d => d === "desc" ? "asc" : "desc");
    } else { 
      setSortKey(key); 
      setSortDir("desc"); 
    }
  };

  if (loading) return <div>Loading standings...</div>;

  return (
    <table className="standings-table">
      <thead>
        <tr>
          <th>Team</th>
          <th onClick={() => handleSort("wins")} className="sortable">W</th>
          <th onClick={() => handleSort("losses")} className="sortable">L</th>
          <th onClick={() => handleSort("pointsFor")} className="sortable">PF</th>
          <th onClick={() => handleSort("pointDiff")} className="sortable">DIFF</th>
        </tr>
      </thead>
      <tbody>
        {sorted.map(team => (
          <tr key={team.abbreviation}
              className={team.abbreviation === "PIT" ? "steelers-row" : ""}>
            <td>{team.name}</td>
            <td>{team.wins}</td>
            <td>{team.losses}</td>
            <td>{team.pointsFor}</td>
            <td className={team.pointDiff > 0 ? "positive" : "negative"}>
              {team.pointDiff > 0 ? "+" : ""}{team.pointDiff}
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  );
};
