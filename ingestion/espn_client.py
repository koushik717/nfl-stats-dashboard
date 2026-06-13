import httpx
import psycopg2
from datetime import datetime
import time
import os

ESPN_BASE = "https://site.api.espn.com/apis/site/v2/sports/football/nfl"

DB_HOST = os.getenv("DB_HOST", "localhost")
DB_NAME = os.getenv("DB_NAME", "nflstats")
DB_USER = os.getenv("DB_USER", "postgres")
DB_PASS = os.getenv("DB_PASS", "postgres")

def fetch_teams():
    r = httpx.get(f"{ESPN_BASE}/teams", timeout=10.0)
    return r.json()["sports"][0]["leagues"][0]["teams"]

def fetch_scoreboard(week: int, season: int = 2024):
    r = httpx.get(f"{ESPN_BASE}/scoreboard", params={"week": week, "seasontype": 2}, timeout=10.0)
    return r.json().get("events", [])

def upsert_teams(conn, teams):
    cur = conn.cursor()
    for team_data in teams:
        t = team_data["team"]
        cur.execute("""
            INSERT INTO teams (espn_id, name, abbreviation, logo_url)
            VALUES (%s, %s, %s, %s)
            ON CONFLICT (espn_id) DO UPDATE
            SET name = EXCLUDED.name, abbreviation = EXCLUDED.abbreviation, logo_url = EXCLUDED.logo_url
        """, (t["id"], t["displayName"], t["abbreviation"], t.get("logos", [{}])[0].get("href")))
    conn.commit()
    cur.close()

def upsert_games(conn, events):
    cur = conn.cursor()
    for event in events:
        comp = event["competitions"][0]
        home = next(t for t in comp["competitors"] if t["homeAway"] == "home")
        away = next(t for t in comp["competitors"] if t["homeAway"] == "away")
        
        # Determine winning teams to update standings simply here
        
        cur.execute("""
            INSERT INTO games (espn_game_id, home_team_id, away_team_id,
                home_score, away_score, game_date, season, week, status)
            SELECT %s,
                (SELECT id FROM teams WHERE espn_id = %s),
                (SELECT id FROM teams WHERE espn_id = %s),
                %s, %s, %s, %s, %s, %s
            ON CONFLICT (espn_game_id) DO UPDATE
            SET home_score = EXCLUDED.home_score,
                away_score = EXCLUDED.away_score,
                status = EXCLUDED.status
        """, (
            event["id"],
            home["team"]["id"], away["team"]["id"],
            int(home.get("score", 0)), int(away.get("score", 0)),
            event["date"][:10], 2024,
            event.get("week", {}).get("number", 1),
            comp["status"]["type"]["name"]
        ))
        
        # Very simple standings update based on this game for demo
        # In a real app this would be more complex and aggregated
        home_win = 1 if int(home.get("score", 0)) > int(away.get("score", 0)) else 0
        home_loss = 1 if int(home.get("score", 0)) < int(away.get("score", 0)) else 0
        away_win = 1 if int(away.get("score", 0)) > int(home.get("score", 0)) else 0
        away_loss = 1 if int(away.get("score", 0)) < int(home.get("score", 0)) else 0
        
        cur.execute("""
            INSERT INTO team_standings (team_id, season, wins, losses, points_for, points_against, win_percentage)
            VALUES ((SELECT id FROM teams WHERE espn_id = %s), 2024, %s, %s, %s, %s, %s)
            ON CONFLICT (team_id, season) DO UPDATE
            SET wins = team_standings.wins + EXCLUDED.wins,
                losses = team_standings.losses + EXCLUDED.losses,
                points_for = team_standings.points_for + EXCLUDED.points_for,
                points_against = team_standings.points_against + EXCLUDED.points_against
        """, (home["team"]["id"], home_win, home_loss, int(home.get("score", 0)), int(away.get("score", 0)), home_win))
        
        cur.execute("""
            INSERT INTO team_standings (team_id, season, wins, losses, points_for, points_against, win_percentage)
            VALUES ((SELECT id FROM teams WHERE espn_id = %s), 2024, %s, %s, %s, %s, %s)
            ON CONFLICT (team_id, season) DO UPDATE
            SET wins = team_standings.wins + EXCLUDED.wins,
                losses = team_standings.losses + EXCLUDED.losses,
                points_for = team_standings.points_for + EXCLUDED.points_for,
                points_against = team_standings.points_against + EXCLUDED.points_against
        """, (away["team"]["id"], away_win, away_loss, int(away.get("score", 0)), int(home.get("score", 0)), away_win))
        
    conn.commit()
    cur.close()

def run_ingestion():
    # Retry connection
    conn = None
    for i in range(5):
        try:
            conn = psycopg2.connect(
                host=DB_HOST, dbname=DB_NAME,
                user=DB_USER, password=DB_PASS
            )
            break
        except Exception as e:
            print(f"Failed to connect to DB: {e}. Retrying...")
            time.sleep(5)
            
    if not conn:
        print("Could not connect to DB. Exiting.")
        return

    print(f"[{datetime.now()}] Starting ingestion...")
    teams = fetch_teams()
    upsert_teams(conn, teams)
    # Clear team_standings so we can recount simply
    cur = conn.cursor()
    cur.execute("DELETE FROM team_standings WHERE season = 2024")
    conn.commit()
    cur.close()

    for week in range(1, 19):
        print(f"Fetching week {week}...")
        events = fetch_scoreboard(week)
        upsert_games(conn, events)
        
    # Update win_percentage
    cur = conn.cursor()
    cur.execute("""
        UPDATE team_standings 
        SET win_percentage = CASE WHEN wins + losses > 0 THEN wins::DECIMAL / (wins + losses) ELSE 0 END
    """)
    conn.commit()
    cur.close()

    conn.close()
    print(f"[{datetime.now()}] Ingestion complete.")
