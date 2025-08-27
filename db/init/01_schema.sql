CREATE TABLE IF NOT EXISTS country (
  code CHAR(3) PRIMARY KEY,
  name TEXT NOT NULL,
  continent TEXT NOT NULL,
  region TEXT,
  population INTEGER,
  capital BIGINT
);

CREATE TABLE IF NOT EXISTS city (
  id BIGSERIAL PRIMARY KEY,
  name TEXT NOT NULL,
  country_code CHAR(3) NOT NULL REFERENCES country(code) ON DELETE CASCADE,
  district TEXT,
  population INTEGER
);

CREATE TABLE IF NOT EXISTS country_language (
  country_code CHAR(3) NOT NULL REFERENCES country(code) ON DELETE CASCADE,
  language TEXT NOT NULL,
  is_official BOOLEAN NOT NULL DEFAULT FALSE,
  percentage DOUBLE PRECISION,
  PRIMARY KEY (country_code, language)
);
