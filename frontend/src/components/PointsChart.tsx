import { BarChart, Bar, XAxis, YAxis, Tooltip, CartesianGrid, ResponsiveContainer } from "recharts";
import { Game } from "../hooks/useGames";

interface PointsChartProps {
  games: Game[];
}

export const PointsChart = ({ games }: PointsChartProps) => {
  const data = games.map(g => ({
    week: `Wk ${g.week}`,
    scored: g.isSteelersHome ? g.homeScore : g.awayScore,
    allowed: g.isSteelersHome ? g.awayScore : g.homeScore,
    result: (g.isSteelersHome ? g.homeScore : g.awayScore) >
            (g.isSteelersHome ? g.awayScore : g.homeScore) ? "W" : "L"
  }));

  return (
    <ResponsiveContainer width="100%" height={300}>
      <BarChart data={data}>
        <CartesianGrid strokeDasharray="3 3" />
        <XAxis dataKey="week" />
        <YAxis />
        <Tooltip />
        <Bar dataKey="scored" fill="#FFB612" name="Points Scored" />
        <Bar dataKey="allowed" fill="#101820" name="Points Allowed" />
      </BarChart>
    </ResponsiveContainer>
  );
};
