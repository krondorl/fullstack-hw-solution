package com.aldisued.iot.monitoring;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorType;
import com.aldisued.iot.monitoring.repository.SensorRepository;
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
  private DataSource dataSource;

  @Test
  void seedsEmptyTableAndKeepsExistingSensors() throws Exception {
    mockMvc.perform(get("/sensors"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[*].type").value(
            contains("ATMOSPHERIC_PRESSURE", "HUMIDITY", "TEMPERATURE")));

    sensors.deleteAll();
    var existing = sensors.save(new Sensor("Existing sensor", SensorType.HUMIDITY));
    new ResourceDatabasePopulator(new ClassPathResource("sensors.sql")).execute(dataSource);
    assertThat(sensors.findAll()).containsExactly(existing);
  }
}
