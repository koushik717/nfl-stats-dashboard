-- Points differential by team
CREATE VIEW team_performance AS
SELECT 
    t.name,
    t.abbreviation,
    ts.wins,
    ts.losses,
    ts.points_for,
    ts.points_against,
    ts.points_for - ts.points_against AS point_differential,
    ROUND(ts.points_for::DECIMAL / NULLIF(ts.wins + ts.losses, 0), 1) AS avg_points_per_game,
    ROUND(ts.win_percentage * 100, 1) AS win_pct
FROM teams t
JOIN team_standings ts ON t.id = ts.team_id
ORDER BY ts.wins DESC;

-- Steelers home vs away performance
CREATE VIEW steelers_home_away AS
SELECT
    CASE WHEN g.home_team_id = (SELECT id FROM teams WHERE abbreviation = 'PIT')
         THEN 'Home' ELSE 'Away' END AS game_location,
    COUNT(*) AS games_played,
    SUM(CASE WHEN 
        (g.home_team_id = (SELECT id FROM teams WHERE abbreviation = 'PIT') AND g.home_score > g.away_score)
        OR
        (g.away_team_id = (SELECT id FROM teams WHERE abbreviation = 'PIT') AND g.away_score > g.home_score)
        THEN 1 ELSE 0 END) AS wins,
    ROUND(AVG(CASE WHEN g.home_team_id = (SELECT id FROM teams WHERE abbreviation = 'PIT')
         THEN g.home_score ELSE g.away_score END), 1) AS avg_points_scored
FROM games g
WHERE g.home_team_id = (SELECT id FROM teams WHERE abbreviation = 'PIT')
   OR g.away_team_id = (SELECT id FROM teams WHERE abbreviation = 'PIT')
GROUP BY game_location;
