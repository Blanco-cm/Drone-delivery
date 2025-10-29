package com.example.dronezb.controller;

import com.example.dronezb.dto.DroneDTO;
import com.example.dronezb.dto.LoadDroneRequest;
import com.example.dronezb.model.Drone;
import com.example.dronezb.model.Medication;
import com.example.dronezb.service.DroneService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drones")
// Remove @CrossOrigin annotation since we're handling CORS globally
public class DroneController {

    private final DroneService droneService;

    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    @PostMapping("/register")
    public ResponseEntity<Drone> registerDrone(@Valid @RequestBody DroneDTO droneDTO) {
        Drone drone = droneService.registerDrone(droneDTO);
        return ResponseEntity.ok(drone);
    }

    @PostMapping("/load")
    public ResponseEntity<Drone> loadDroneWithMedications(@Valid @RequestBody LoadDroneRequest loadRequest) {
        Drone drone = droneService.loadDroneWithMedications(loadRequest);
        return ResponseEntity.ok(drone);
    }

    @GetMapping("/{serialNumber}/medications")
    public ResponseEntity<List<Medication>> getLoadedMedications(@PathVariable String serialNumber) {
        List<Medication> medications = droneService.getLoadedMedications(serialNumber);
        return ResponseEntity.ok(medications);
    }

    @GetMapping("/available")
    public ResponseEntity<List<Drone>> getAvailableDronesForLoading() {
        List<Drone> availableDrones = droneService.getAvailableDronesForLoading();
        return ResponseEntity.ok(availableDrones);
    }

    @GetMapping("/{serialNumber}/battery")
    public ResponseEntity<Integer> getDroneBatteryLevel(@PathVariable String serialNumber) {
        int batteryLevel = droneService.getDroneBatteryLevel(serialNumber);
        return ResponseEntity.ok(batteryLevel);
    }

    @GetMapping
    public ResponseEntity<List<Drone>> getAllDrones() {
        List<Drone> drones = droneService.getAllDrones();
        return ResponseEntity.ok(drones);
    }
}