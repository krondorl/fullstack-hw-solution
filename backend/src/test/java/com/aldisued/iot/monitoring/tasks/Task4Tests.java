package com.aldisued.iot.monitoring.tasks;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.aldisued.iot.monitoring.IntegrationTestBase;
import com.aldisued.iot.monitoring.dto.SensorDto;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorType;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

public class Task4Tests extends IntegrationTestBase {

  private static final String BASE_ENDPOINT = "/sensors";

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Autowired
  private SensorRepository sensorRepository;

  @AfterEach
  public void tearDown() {
    sensorRepository.deleteAll();
  }

  @Test
  public void listSensors() throws Exception {
    mockMvc.perform(MockMvcRequestBuilders.get(BASE_ENDPOINT))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(0));

    Sensor temperature = sensorRepository.save(new Sensor("Temperature", SensorType.TEMPERATURE));
    Sensor humidity = sensorRepository.save(new Sensor("Humidity", SensorType.HUMIDITY));

    mockMvc.perform(MockMvcRequestBuilders.get(BASE_ENDPOINT))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(2))
        .andExpect(jsonPath("$[0].id").value(humidity.getId().toString()))
        .andExpect(jsonPath("$[0].name").value("Humidity"))
        .andExpect(jsonPath("$[0].type").value("HUMIDITY"))
        .andExpect(jsonPath("$[1].id").value(temperature.getId().toString()))
        .andExpect(jsonPath("$[1].name").value("Temperature"))
        .andExpect(jsonPath("$[1].type").value("TEMPERATURE"));
  }

  @Test
  public void tryCreateSensorWithoutName() throws Exception {
    var sensorDto = new SensorDto(
        null,
        SensorType.TEMPERATURE
    );;
    mockMvc.perform(MockMvcRequestBuilders.post(BASE_ENDPOINT)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(sensorDto)))
        .andExpect(status().isBadRequest());
  }

  @Test
  public void tryToSave2SensorsWithTheSameName() throws Exception {
    var sensorDto = new SensorDto(
        "TestSensor",
        SensorType.TEMPERATURE
    );;

    mockMvc.perform(MockMvcRequestBuilders.post(BASE_ENDPOINT)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(sensorDto)))
        .andExpect(status().isOk());

    mockMvc.perform(MockMvcRequestBuilders.post(BASE_ENDPOINT)
            .contentType(MediaType.APPLICATION_JSON)
            .content(objectMapper.writeValueAsString(sensorDto)))
        .andExpect(status().isConflict());
  }
}
