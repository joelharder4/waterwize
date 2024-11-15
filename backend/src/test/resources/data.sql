-- SITE LOCATION DATA --
INSERT INTO site_location (address, latitude, longitude) VALUES ('123 Bubblegum Street', '123.456', '789.101');
INSERT INTO site_location (address, latitude, longitude) VALUES ('456 Bubblegum Street', '112.131', '415.161');

-- CONTAMINANT DATA --
INSERT INTO contaminant (contaminant, unit, average_minimum, average_maximum, contaminant_limit) VALUES ('Contaminant A', 'grams', 12.5888, 100.2, 250.0);
INSERT INTO contaminant (contaminant, unit, average_minimum, average_maximum, contaminant_limit) VALUES ('Contaminant B', 'milligrams', 156.55, 10000, 20000.0);

-- SITE DATA --
-- EMPTY

-- STREAM PARAMETER DATA --
INSERT INTO stream_parameter (parameter, parameter_code, unit, average) VALUES ('Parameter A', 'PA', 'Grams', 12.00)