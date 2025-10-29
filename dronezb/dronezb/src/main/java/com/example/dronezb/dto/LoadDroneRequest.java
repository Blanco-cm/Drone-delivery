package com.example.dronezb.dto;

import java.util.List;

public class LoadDroneRequest {
    private String droneSerialNumber;
    private List<MedicationDTO> medications;

    // Constructors
    public LoadDroneRequest() {}

    public LoadDroneRequest(String droneSerialNumber, List<MedicationDTO> medications) {
        this.droneSerialNumber = droneSerialNumber;
        this.medications = medications;
    }

    // Getters and Setters
    public String getDroneSerialNumber() { return droneSerialNumber; }
    public void setDroneSerialNumber(String droneSerialNumber) { this.droneSerialNumber = droneSerialNumber; }

    public List<MedicationDTO> getMedications() { return medications; }
    public void setMedications(List<MedicationDTO> medications) { this.medications = medications; }
}