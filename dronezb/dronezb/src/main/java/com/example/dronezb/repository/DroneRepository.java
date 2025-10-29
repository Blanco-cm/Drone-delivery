package com.example.dronezb.repository;

import com.example.dronezb.model.Drone;
import com.example.dronezb.model.DroneState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DroneRepository extends JpaRepository<Drone, String> {
    Optional<Drone> findBySerialNumber(String serialNumber);

    List<Drone> findByStateIn(List<DroneState> states);

    @Query("SELECT d FROM Drone d WHERE d.state IN :states AND d.batteryCapacity >= 25")
    List<Drone> findAvailableDronesForLoading(@Param("states") List<DroneState> availableStates);
}