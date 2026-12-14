INSERT INTO sensors (id, name, type)
SELECT seed.id::uuid, seed.name, seed.type
FROM (VALUES
    ('c4cb447b-30a0-4426-8a7b-8b7204f2dc3a', 'Temperature Sensor', 'TEMPERATURE'),
    ('cca3dcfb-de64-4a05-8b45-1e51858b78e8', 'Humidity Sensor', 'HUMIDITY'),
    ('daf12b71-7702-4864-8e1c-8827b26cb6a6', 'Atmospheric Pressure Sensor', 'ATMOSPHERIC_PRESSURE')
) AS seed(id, name, type)
WHERE NOT EXISTS (SELECT 1 FROM sensors)
ON CONFLICT DO NOTHING;
