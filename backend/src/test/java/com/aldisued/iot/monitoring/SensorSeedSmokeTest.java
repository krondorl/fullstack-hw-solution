package com.aldisued.iot.monitoring;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorType;
import com.aldisued.iot.monitoring.repository.AlertRepository;
import com.aldisued.iot.monitoring.repository.SensorReadingRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import com.aldisued.iot.monitoring.service.SensorReadingService;
import java.time.LocalDateTime;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

@TestPropertySource(properties = {"spring.sql.init.mode=always", "spring.jpa.hibernate.ddl-auto=update"})
class SensorSeedSmokeTest extends IntegrationTestBase {

  @Autowired
  private MockMvc mockMvc;
  @Autowired
  private SensorRepository sensors;
  @Autowired
  private SensorReadingRepository readings;
  @Autowired
  private AlertRepository alerts;
  @Autowired
  private SensorReadingService sensorReadingService;
  @Autowired
  private DataSource dataSource;

  @Test
  void seedsEmptyTablesAndKeepsExistingData() throws Exception {
    mockMvc.perform(get("/sensors"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[*].type").value(
            contains("ATMOSPHERIC_PRESSURE", "HUMIDITY", "TEMPERATURE")));

    mockMvc.perform(get("/sensor-readings"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(9));
    mockMvc.perform(get("/alerts"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[*].message").value(contains(
            "Temperature above threshold", "Humidity below threshold",
            "Atmospheric pressure below threshold")))
        .andExpect(jsonPath("$[0].id").isNumber())
        .andExpect(jsonPath("$[0].sensorId").value("c4cb447b-30a0-4426-8a7b-8b7204f2dc3a"))
        .andExpect(jsonPath("$[0].timestamp").isString());

    var seededReadings = readings.findAllResponses();
    var seededAlerts = alerts.findAllResponses();
    var startupScripts = new ResourceDatabasePopulator(new ClassPathResource("sensors.sql"),
        new ClassPathResource("sensor-readings.sql"), new ClassPathResource("alerts.sql"));
    startupScripts.execute(dataSource);
    assertThat(readings.findAllResponses()).containsExactlyElementsOf(seededReadings);
    assertThat(alerts.findAllResponses()).containsExactlyElementsOf(seededAlerts);

    alerts.deleteAll();
    mockMvc.perform(get("/alerts"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(0));
    readings.deleteAll();
    sensors.deleteAll();
    var existing = sensors.save(new Sensor("Existing sensor", SensorType.HUMIDITY));
    startupScripts.execute(dataSource);
    assertThat(sensors.findAll()).containsExactly(existing);
    assertThat(readings.findAllResponses()).hasSize(3)
        .allSatisfy(reading -> assertThat(reading.sensorId()).isEqualTo(existing.getId()));
    assertThat(alerts.findAllResponses()).singleElement()
        .satisfies(alert -> assertThat(alert.sensorId()).isEqualTo(existing.getId()));

    var saved = sensorReadingService.saveSensorReading(new SensorReadingDto(
        existing.getId(), 0.5, LocalDateTime.of(2026, 1, 1, 12, 0)));
    assertThat(readings.findAllResponses()).hasSize(4)
        .anySatisfy(reading -> assertThat(reading.id()).isEqualTo(saved.getId()));
  }
}
