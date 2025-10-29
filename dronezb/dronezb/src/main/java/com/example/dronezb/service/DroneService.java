package com.example.dronezb.service;

import com.example.dronezb.dto.DroneDTO;
import com.example.dronezb.dto.LoadDroneRequest;
import com.example.dronezb.model.Drone;
import com.example.dronezb.model.Medication;

import java.util.List;

public interface DroneService {
    Drone registerDrone(DroneDTO droneDTO);
    Drone loadDroneWithMedications(LoadDroneRequest loadRequest);
    List<Medication> getLoadedMedications(String droneSerialNumber);
    List<Drone> getAvailableDronesForLoading();
    int getDroneBatteryLevel(String droneSerialNumber);
    List<Drone> getAllDrones();
    void checkDronesBatteryLevels();
}