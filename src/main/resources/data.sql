-- Minimal seed data for demo purposes
INSERT INTO country(code, name, continent, region, surface_area, population, local_name, government_form, head_of_state, capital, code2)
VALUES ('USA', 'United States', 'North America', 'North America', 9631418, 331000000, 'United States', 'Federal Republic', 'President', NULL, 'US')
ON CONFLICT (code) DO NOTHING;

INSERT INTO city(name, country_code, district, population)
VALUES ('New York', 'USA', 'New York', 8008278);

UPDATE country SET capital = (SELECT id FROM city WHERE name='New York' AND country_code='USA' LIMIT 1) WHERE code='USA';

INSERT INTO countrylanguage(country_code, language, is_official, percentage)
VALUES ('USA', 'English', TRUE, 95.0)
ON CONFLICT DO NOTHING;
