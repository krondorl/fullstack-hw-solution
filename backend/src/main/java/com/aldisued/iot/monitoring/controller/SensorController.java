package com.aldisued.iot.monitoring.controller;

import com.aldisued.iot.monitoring.dto.SensorDto;
import com.aldisued.iot.monitoring.dto.SensorResponse;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.service.SensorService;
import jakarta.validation.Valid;
import java.util.List;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/sensors")
public class SensorController {

  private final SensorService sensorService;

  public SensorController(SensorService sensorService) {
    this.sensorService = sensorService;
  }

  @GetMapping
  public List<SensorResponse> getSensors() {
    return sensorService.findAllSensors();
  }

  @PostMapping
  public Sensor saveSensor(@Valid @RequestBody SensorDto sensorDto) {
    try {
      return sensorService.saveSensor(sensorDto);
    } catch (DataIntegrityViolationException ex) {
      if (ex.getCause() instanceof ConstraintViolationException violation
          && Sensor.NAME_UNIQUE_CONSTRAINT.equals(violation.getConstraintName())) {
        throw new ResponseStatusException(HttpStatus.CONFLICT, "Sensor name already exists", ex);
      }
      throw ex;
    }
  }
}
