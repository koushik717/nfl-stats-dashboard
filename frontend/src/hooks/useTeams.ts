import { useState, useEffect } from 'react';
import axios from 'axios';

const API_BASE = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';

export interface TeamPerformance {
  name: string;
  abbreviation: string;
  wins: number;
  losses: number;
  pointsFor: number;
  pointsAgainst: number;
  pointDiff: number;
  avgPointsPerGame: number;
}

export const useTeams = () => {
  const [standings, setStandings] = useState<TeamPerformance[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchStandings = async () => {
      try {
        const response = await axios.get(`${API_BASE}/standings?season=2024`);
        setStandings(response.data);
      } catch (error) {
        console.error("Failed to fetch standings", error);
      } finally {
        setLoading(false);
      }
    };

    fetchStandings();
  }, []);

  return { standings, loading };
};
