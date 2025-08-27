-- Minimal seed subset of the classic world DB
INSERT INTO country (code, name, continent, region, population, capital) VALUES
  ('USA','United States','North_America','North America',331002000,NULL),
  ('GBR','United Kingdom','Europe','British Isles',67220000,NULL),
  ('FRA','France','Europe','Western Europe',67500000,NULL)
ON CONFLICT (code) DO NOTHING;

INSERT INTO city (name, country_code, district, population) VALUES
  ('New York','USA','New York',8008278),
  ('Los Angeles','USA','California',3694820),
  ('London','GBR','England',7285000),
  ('Paris','FRA','Île-de-France',2148000);

-- Link capitals to city ids
UPDATE country SET capital = (SELECT id FROM city WHERE name='Washington' AND country_code='USA') WHERE code='USA' AND capital IS NULL;
UPDATE country SET capital = (SELECT id FROM city WHERE name='London' AND country_code='GBR') WHERE code='GBR' AND capital IS NULL;
UPDATE country SET capital = (SELECT id FROM city WHERE name='Paris' AND country_code='FRA') WHERE code='FRA' AND capital IS NULL;

-- Languages
INSERT INTO country_language (country_code, language, is_official, percentage) VALUES
  ('USA','English', TRUE, 82.1),
  ('USA','Spanish', FALSE, 10.7),
  ('GBR','English', TRUE, 98.0),
  ('FRA','French', TRUE, 100.0)
ON CONFLICT DO NOTHING;
