package com.example.dronezb.service;

import com.example.dronezb.dto.DroneDTO;
import com.example.dronezb.dto.LoadDroneRequest;
import com.example.dronezb.dto.MedicationDTO;
import com.example.dronezb.model.*;
import com.example.dronezb.repository.DroneBatteryAuditRepository;
import com.example.dronezb.repository.DroneRepository;
import com.example.dronezb.repository.MedicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DroneServiceImpl implements DroneService {

    private final DroneRepository droneRepository;
    private final MedicationRepository medicationRepository;
    private final DroneBatteryAuditRepository batteryAuditRepository;

    public DroneServiceImpl(DroneRepository droneRepository,
                            MedicationRepository medicationRepository,
                            DroneBatteryAuditRepository batteryAuditRepository) {
        this.droneRepository = droneRepository;
        this.medicationRepository = medicationRepository;
        this.batteryAuditRepository = batteryAuditRepository;
    }

    @Override
    public Drone registerDrone(DroneDTO droneDTO) {
        if (droneRepository.existsById(droneDTO.getSerialNumber())) {
            throw new IllegalArgumentException("Drone with serial number " + droneDTO.getSerialNumber() + " already exists");
        }

        Drone drone = new Drone(
                droneDTO.getSerialNumber(),
                droneDTO.getModel(),
                droneDTO.getWeightLimit(),
                droneDTO.getBatteryCapacity()
        );

        return droneRepository.save(drone);
    }

    @Override
    public Drone loadDroneWithMedications(LoadDroneRequest loadRequest) {
        Drone drone = droneRepository.findBySerialNumber(loadRequest.getDroneSerialNumber())
                .orElseThrow(() -> new IllegalArgumentException("Drone not found"));

        // Check battery level
        if (drone.getBatteryCapacity() < 25) {
            throw new IllegalStateException("Cannot load drone: battery level below 25%");
        }

        // Check if drone is in appropriate state
        if (drone.getState() != DroneState.IDLE && drone.getState() != DroneState.LOADING) {
            throw new IllegalStateException("Drone is not available for loading. Current state: " + drone.getState());
        }

        // Calculate total weight of new medications
        double totalWeight = loadRequest.getMedications().stream()
                .mapToDouble(MedicationDTO::getWeight)
                .sum();

        // Check weight limit
        double currentLoad = drone.getMedications() != null ?
                drone.getMedications().stream().mapToDouble(Medication::getWeight).sum() : 0;

        if (currentLoad + totalWeight > drone.getWeightLimit()) {
            throw new IllegalStateException("Cannot load medications: total weight exceeds drone capacity");
        }

        // Update drone state
        drone.setState(DroneState.LOADING);
        droneRepository.save(drone);

        // Create and save medications
        List<Medication> medications = loadRequest.getMedications().stream()
                .map(medDTO -> {
                    Medication medication = new Medication(
                            medDTO.getName(),
                            medDTO.getWeight(),
                            medDTO.getCode(),
                            medDTO.getImageUrl()
                    );
                    medication.setDrone(drone);
                    return medication;
                })
                .toList();

        medicationRepository.saveAll(medications);

        // Update drone to LOADED state
        drone.setState(DroneState.LOADED);
        return droneRepository.save(drone);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Medication> getLoadedMedications(String droneSerialNumber) {
        if (!droneRepository.existsById(droneSerialNumber)) {
            throw new IllegalArgumentException("Drone not found");
        }
        return medicationRepository.findByDroneSerialNumber(droneSerialNumber);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Drone> getAvailableDronesForLoading() {
        List<DroneState> availableStates = List.of(DroneState.IDLE, DroneState.LOADING);
        return droneRepository.findAvailableDronesForLoading(availableStates);
    }

    @Override
    @Transactional(readOnly = true)
    public int getDroneBatteryLevel(String droneSerialNumber) {
        Drone drone = droneRepository.findBySerialNumber(droneSerialNumber)
                .orElseThrow(() -> new IllegalArgumentException("Drone not found"));
        return drone.getBatteryCapacity();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Drone> getAllDrones() {
        return droneRepository.findAll();
    }

    @Override
    public void checkDronesBatteryLevels() {
        List<Drone> drones = droneRepository.findAll();

        for (Drone drone : drones) {
            DroneBatteryAudit audit = new DroneBatteryAudit(
                    drone.getSerialNumber(),
                    drone.getBatteryCapacity()
            );
            batteryAuditRepository.save(audit);
        }
    }
}