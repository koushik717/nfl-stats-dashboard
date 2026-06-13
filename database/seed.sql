-- Initial dummy seed if espn_client hasn't run yet.
-- The ingestion script will upsert over this.

INSERT INTO teams (espn_id, name, abbreviation, conference, division)
VALUES ('23', 'Pittsburgh Steelers', 'PIT', 'AFC', 'North')
ON CONFLICT DO NOTHING;
