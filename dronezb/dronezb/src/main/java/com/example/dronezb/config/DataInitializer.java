package com.example.dronezb.config;

import com.example.dronezb.model.Drone;
import com.example.dronezb.model.DroneModel;
import com.example.dronezb.repository.DroneRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final DroneRepository droneRepository;

    public DataInitializer(DroneRepository droneRepository) {
        this.droneRepository = droneRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Initialize with 10 drones as per requirements
        if (droneRepository.count() == 0) {
            droneRepository.save(new Drone("DRN001", DroneModel.LIGHTWEIGHT, 200, 100));
            droneRepository.save(new Drone("DRN002", DroneModel.LIGHTWEIGHT, 200, 85));
            droneRepository.save(new Drone("DRN003", DroneModel.MIDDLEWEIGHT, 300, 90));
            droneRepository.save(new Drone("DRN004", DroneModel.MIDDLEWEIGHT, 300, 30));
            droneRepository.save(new Drone("DRN005", DroneModel.CRUISERWEIGHT, 400, 95));
            droneRepository.save(new Drone("DRN006", DroneModel.CRUISERWEIGHT, 400, 20));
            droneRepository.save(new Drone("DRN007", DroneModel.HEAVYWEIGHT, 500, 100));
            droneRepository.save(new Drone("DRN008", DroneModel.HEAVYWEIGHT, 500, 45));
            droneRepository.save(new Drone("DRN009", DroneModel.HEAVYWEIGHT, 500, 80));
            droneRepository.save(new Drone("DRN010", DroneModel.HEAVYWEIGHT, 500, 15));
        }
    }
}