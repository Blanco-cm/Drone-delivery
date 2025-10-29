package com.example.dronezb.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "drones")
public class Drone {
    @Id
    @NotBlank(message = "Serial number is required")
    @Column(name = "serial_number", length = 100, unique = true)
    private String serialNumber;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Model is required")
    @Column(name = "model")
    private DroneModel model;

    @Max(value = 500, message = "Weight limit cannot exceed 500gr")
    @Column(name = "weight_limit")
    private double weightLimit;

    @Column(name = "battery_capacity")
    private int batteryCapacity; // percentage

    @Enumerated(EnumType.STRING)
    @Column(name = "state")
    private DroneState state = DroneState.IDLE;

    @OneToMany(mappedBy = "drone", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Medication> medications = new ArrayList<>();

    // Constructors
    public Drone() {}

    public Drone(String serialNumber, DroneModel model, double weightLimit, int batteryCapacity) {
        this.serialNumber = serialNumber;
        this.model = model;
        this.weightLimit = weightLimit;
        this.batteryCapacity = batteryCapacity;
        this.state = DroneState.IDLE;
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

    public List<Medication> getMedications() { return medications; }
    public void setMedications(List<Medication> medications) { this.medications = medications; }

    public double getCurrentLoadWeight() {
        return medications.stream().mapToDouble(Medication::getWeight).sum();
    }

    public boolean canCarryWeight(double additionalWeight) {
        return getCurrentLoadWeight() + additionalWeight <= weightLimit;
    }
}