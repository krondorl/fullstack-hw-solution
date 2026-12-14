BEGIN;

LOCK TABLE sensor_readings IN SHARE ROW EXCLUSIVE MODE;

INSERT INTO sensor_readings (id, sensor_id, value, timestamp)
SELECT nextval('sensor_readings_seq'), sensor.id, sample.value,
       LOCALTIMESTAMP - sample.age
FROM sensors AS sensor
JOIN (VALUES
    ('TEMPERATURE', 21.4, INTERVAL '2 hours'),
    ('TEMPERATURE', 22.1, INTERVAL '1 hour'),
    ('TEMPERATURE', 22.6, INTERVAL '15 minutes'),
    ('HUMIDITY', 0.48, INTERVAL '2 hours'),
    ('HUMIDITY', 0.46, INTERVAL '1 hour'),
    ('HUMIDITY', 0.44, INTERVAL '15 minutes'),
    ('ATMOSPHERIC_PRESSURE', 101.3, INTERVAL '2 hours'),
    ('ATMOSPHERIC_PRESSURE', 101.2, INTERVAL '1 hour'),
    ('ATMOSPHERIC_PRESSURE', 101.1, INTERVAL '15 minutes')
) AS sample(type, value, age) ON sensor.type = sample.type
WHERE NOT EXISTS (SELECT 1 FROM sensor_readings);

COMMIT;
