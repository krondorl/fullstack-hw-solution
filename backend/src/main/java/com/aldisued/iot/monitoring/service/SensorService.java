package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.SensorDto;
import com.aldisued.iot.monitoring.dto.SensorResponse;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class SensorService {

  private final SensorRepository sensorRepository;

  public SensorService(SensorRepository sensorRepository) {
    this.sensorRepository = sensorRepository;
  }

  public List<SensorResponse> findAllSensors() {
    return sensorRepository.findAll(Sort.by("name")).stream()
        .map(sensor -> new SensorResponse(sensor.getId(), sensor.getName(), sensor.getType()))
        .toList();
  }

  public Sensor saveSensor(SensorDto sensor) {
    return sensorRepository.save(new Sensor(
        sensor.name(),
        sensor.type()
    ));
  }
}
