package com.aldisued.iot.monitoring.controller;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.dto.AlertResponse;
import com.aldisued.iot.monitoring.service.AlertService;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/alerts")
public class AlertController {

  private final AlertService alertService;

  public AlertController(AlertService alertService) {
    this.alertService = alertService;
  }

  @GetMapping
  public List<AlertResponse> getAlerts() {
    return alertService.findAllAlerts();
  }

  @GetMapping("/latest")
  public ResponseEntity<AlertDto> getLatestAlert(@RequestParam("sensorId") UUID sensorId) {
    return ResponseEntity.of(alertService.findLastAlertBySensorId(sensorId));
  }
}
