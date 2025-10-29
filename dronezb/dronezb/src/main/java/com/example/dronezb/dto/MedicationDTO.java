package com.example.dronezb.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class MedicationDTO {
    @Pattern(regexp = "^[a-zA-Z0-9_-]+$", message = "Name can only contain letters, numbers, '-', and '_'")
    private String name;

    @Positive(message = "Weight must be positive")
    private double weight;

    @Pattern(regexp = "^[A-Z0-9_]+$", message = "Code can only contain uppercase letters, numbers, and underscore")
    private String code;

    private String imageUrl;

    // Constructors
    public MedicationDTO() {}

    public MedicationDTO(String name, double weight, String code, String imageUrl) {
        this.name = name;
        this.weight = weight;
        this.code = code;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}