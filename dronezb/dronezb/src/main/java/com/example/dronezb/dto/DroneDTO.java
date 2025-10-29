package com.example.dronezb.dto;

import com.example.dronezb.model.DroneModel;
import com.example.dronezb.model.DroneState;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DroneDTO {
    @NotBlank(message = "Serial number is required")
    private String serialNumber;

    @NotNull(message = "Model is required")
    private DroneModel model;

    @Max(value = 500, message = "Weight limit cannot exceed 500gr")
    private double weightLimit;

    private int batteryCapacity;
    private DroneState state;

    // Constructors
    public DroneDTO() {}

    public DroneDTO(String serialNumber, DroneModel model, double weightLimit, int batteryCapacity) {
        this.serialNumber = serialNumber;
        this.model = model;
        this.weightLimit = weightLimit;
        this.batteryCapacity = batteryCapacity;
    }

    // Getters and Setters
    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public DroneModel getModel() { return model; }
    public void setModel(DroneModel model) { this.model = model; }

    public double getWeightLimit() { return weightLimit; }
    public void setWeightLimit(double weightLimit) { this.weightLimit = weightLimit; }

    public int getBatteryCapacity() { return batteryCapacity; }
    public void setBatteryCapacity(int batteryCapacity) { this.batteryCapacity = batteryCapacity; }

    public DroneState getState() { return state; }
    public void setState(DroneState state) { this.state = state; }
}