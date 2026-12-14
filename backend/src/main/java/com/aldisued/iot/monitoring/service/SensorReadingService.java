package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.dto.SensorReadingResponse;
import com.aldisued.iot.monitoring.entity.SensorReading;
import com.aldisued.iot.monitoring.repository.SensorReadingRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SensorReadingService {

  private final SensorReadingRepository sensorReadingRepository;
  private final SensorRepository sensorRepository;

  public SensorReadingService(SensorReadingRepository sensorReadingRepository,
      SensorRepository sensorRepository) {
    this.sensorReadingRepository = sensorReadingRepository;
    this.sensorRepository = sensorRepository;
  }

  public List<SensorReadingResponse> findAllSensorReadings() {
    return sensorReadingRepository.findAllResponses();
  }

  public SensorReading saveSensorReading(SensorReadingDto sensorReadingDto) {
    var sensorId = sensorReadingDto.sensorId();
    var sensor = sensorRepository.findById(sensorId)
        .orElseThrow(() -> new EntityNotFoundException("Sensor not found: " + sensorId));

    return sensorReadingRepository.save(new SensorReading(
        sensorReadingDto.value(),
        sensorReadingDto.timestamp(),
        sensor
    ));
  }

}
