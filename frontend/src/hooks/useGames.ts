import { useState, useEffect } from 'react';
import axios from 'axios';

const API_BASE = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';

export interface Game {
  id: number;
  homeTeam: { abbreviation: string };
  awayTeam: { abbreviation: string };
  homeScore: number;
  awayScore: number;
  week: number;
  gameDate: string;
  isSteelersHome?: boolean;
}

export const useGames = (teamAbbr: string) => {
  const [games, setGames] = useState<Game[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchGames = async () => {
      try {
        const response = await axios.get(`${API_BASE}/games/team/${teamAbbr}`);
        const formatted = response.data.map((g: Game) => ({
          ...g,
          isSteelersHome: g.homeTeam.abbreviation === teamAbbr
        }));
        setGames(formatted);
      } catch (error) {
        console.error("Failed to fetch games", error);
      } finally {
        setLoading(false);
      }
    };

    fetchGames();
  }, [teamAbbr]);

  return { games, loading };
};
