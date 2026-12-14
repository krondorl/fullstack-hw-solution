BEGIN;

LOCK TABLE alerts IN SHARE ROW EXCLUSIVE MODE;

INSERT INTO alerts (id, sensor_id, message, timestamp)
SELECT nextval('alerts_seq'), sensor.id, sample.message,
       LOCALTIMESTAMP - sample.age
FROM sensors AS sensor
JOIN (VALUES
    ('TEMPERATURE', 'Temperature above threshold', INTERVAL '15 minutes'),
    ('HUMIDITY', 'Humidity below threshold', INTERVAL '1 hour'),
    ('ATMOSPHERIC_PRESSURE', 'Atmospheric pressure below threshold', INTERVAL '2 hours')
) AS sample(type, message, age) ON sensor.type = sample.type
WHERE NOT EXISTS (SELECT 1 FROM alerts);

COMMIT;
