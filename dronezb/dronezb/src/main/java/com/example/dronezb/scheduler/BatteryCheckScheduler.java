package com.example.dronezb.scheduler;

import com.example.dronezb.service.DroneService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BatteryCheckScheduler {

    private static final Logger logger = LoggerFactory.getLogger(BatteryCheckScheduler.class);

    private final DroneService droneService;

    public BatteryCheckScheduler(DroneService droneService) {
        this.droneService = droneService;
    }

    @Scheduled(fixedRate = 300000) // Run every 5 minutes (300,000 ms)
    public void checkDronesBatteryLevels() {
        logger.info("Starting scheduled battery level check for all drones");

        try {
            droneService.checkDronesBatteryLevels();
            logger.info("Completed battery level check for all drones");
        } catch (Exception e) {
            logger.error("Error during battery level check: {}", e.getMessage(), e);
        }
    }
}