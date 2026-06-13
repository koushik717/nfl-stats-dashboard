CREATE TABLE teams (
    id SERIAL PRIMARY KEY,
    espn_id VARCHAR(10) UNIQUE,
    name VARCHAR(100),
    abbreviation VARCHAR(5),
    conference VARCHAR(10),
    division VARCHAR(20),
    logo_url TEXT,
    created_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE games (
    id SERIAL PRIMARY KEY,
    espn_game_id VARCHAR(20) UNIQUE,
    home_team_id INT REFERENCES teams(id),
    away_team_id INT REFERENCES teams(id),
    home_score INT,
    away_score INT,
    game_date DATE,
    season INT,
    week INT,
    game_type VARCHAR(20),
    status VARCHAR(20),
    venue VARCHAR(100),
    created_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE players (
    id SERIAL PRIMARY KEY,
    espn_player_id VARCHAR(20) UNIQUE,
    team_id INT REFERENCES teams(id),
    full_name VARCHAR(100),
    position VARCHAR(10),
    jersey_number INT,
    status VARCHAR(20),
    created_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE player_stats (
    id SERIAL PRIMARY KEY,
    player_id INT REFERENCES players(id),
    game_id INT REFERENCES games(id),
    stat_type VARCHAR(50),
    stat_value DECIMAL(10,2),
    created_at TIMESTAMP DEFAULT NOW(),
    UNIQUE(player_id, game_id, stat_type)
);

CREATE TABLE team_standings (
    id SERIAL PRIMARY KEY,
    team_id INT REFERENCES teams(id),
    season INT,
    wins INT DEFAULT 0,
    losses INT DEFAULT 0,
    ties INT DEFAULT 0,
    points_for INT DEFAULT 0,
    points_against INT DEFAULT 0,
    win_percentage DECIMAL(5,3),
    UNIQUE(team_id, season)
);
