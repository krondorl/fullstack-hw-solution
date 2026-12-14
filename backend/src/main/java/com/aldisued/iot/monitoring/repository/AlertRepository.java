package com.aldisued.iot.monitoring.repository;

import com.aldisued.iot.monitoring.dto.AlertResponse;
import com.aldisued.iot.monitoring.entity.Alert;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface AlertRepository extends JpaRepository<Alert, Long> {

  @Query("""
      select new com.aldisued.iot.monitoring.dto.AlertResponse(
          alert.id, sensor.id, alert.message, alert.timestamp)
      from Alert alert
      left join alert.sensor sensor
      order by alert.timestamp desc, alert.id desc
      """)
  List<AlertResponse> findAllResponses();

  Optional<Alert> findFirstBySensor_IdOrderByTimestampDescIdDesc(UUID sensorId);
}
