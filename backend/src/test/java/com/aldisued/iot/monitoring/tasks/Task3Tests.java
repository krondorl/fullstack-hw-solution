package com.aldisued.iot.monitoring.tasks;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.aldisued.iot.monitoring.IntegrationTestBase;
import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.repository.SensorReadingRepository;
import com.aldisued.iot.monitoring.service.SensorReadingService;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.Sql.ExecutionPhase;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@Sql(scripts = "/sql/task-3-test-data.sql", executionPhase = ExecutionPhase.BEFORE_TEST_CLASS)
public class Task3Tests extends IntegrationTestBase {

  private static final UUID SENSOR_ID = UUID.fromString(
      "e3242ea2-0514-46d3-aad8-b2012980c41c");

  @Autowired
  private SensorReadingService sensorReadingService;

  @Autowired
  private SensorReadingRepository sensorReadingRepository;

  @Autowired
  private MockMvc mockMvc;

  @AfterEach
  public void cleanup() {
    sensorReadingRepository.deleteAll();
  }

  @Test
  public void verifySensorReadingProperties() {
    var sensorReadingDto = testSennsorReadingDto();

    var sensorReadingEntity = sensorReadingService.saveSensorReading(sensorReadingDto);

    Assertions.assertEquals(sensorReadingDto.value(), sensorReadingEntity.getValue());
    Assertions.assertEquals(sensorReadingDto.timestamp(), sensorReadingEntity.getTimestamp());
  }

  @Test
  @Transactional
  public void verifySensorEntity() {
    var sensorReadingDto = testSennsorReadingDto();

    var sensorReadingEntity = sensorReadingService.saveSensorReading(sensorReadingDto);

    Assertions.assertEquals(SENSOR_ID, sensorReadingEntity.getSensor().getId());
  }

  @Test
  void listsSensorReadingsNewestFirst() throws Exception {
    mockMvc.perform(get("/sensor-readings"))
        .andExpect(status().isOk())
        .andExpect(content().json("[]", JsonCompareMode.STRICT));

    var earlierTimestamp = LocalDateTime.of(2026, 1, 1, 8, 0);
    var later = sensorReadingService.saveSensorReading(
        new SensorReadingDto(SENSOR_ID, 24.5, earlierTimestamp.plusHours(1)));
    var earlier = sensorReadingService.saveSensorReading(
        new SensorReadingDto(SENSOR_ID, 23.5, earlierTimestamp));

    mockMvc.perform(get("/sensor-readings"))
        .andExpect(status().isOk())
        .andExpect(content().json("""
            [
              {"id": %d, "sensorId": "%s", "value": 24.5, "timestamp": "2026-01-01T09:00:00"},
              {"id": %d, "sensorId": "%s", "value": 23.5, "timestamp": "2026-01-01T08:00:00"}
            ]
            """.formatted(later.getId(), SENSOR_ID, earlier.getId(), SENSOR_ID),
            JsonCompareMode.STRICT));
  }

  private static @NotNull SensorReadingDto testSennsorReadingDto() {
    return new SensorReadingDto(
        SENSOR_ID,
        23.45,
        LocalDateTime.now().truncatedTo(ChronoUnit.MILLIS)
    );
  }


}
