package com.example.dronezb.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "drone_battery_audit")
public class DroneBatteryAudit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "drone_serial_number")
    private String droneSerialNumber;

    @Column(name = "battery_level")
    private int batteryLevel;

    @Column(name = "checked_at")
    private LocalDateTime checkedAt;

    // Constructors
    public DroneBatteryAudit() {}

    public DroneBatteryAudit(String droneSerialNumber, int batteryLevel) {
        this.droneSerialNumber = droneSerialNumber;
        this.batteryLevel = batteryLevel;
        this.checkedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDroneSerialNumber() { return droneSerialNumber; }
    public void setDroneSerialNumber(String droneSerialNumber) { this.droneSerialNumber = droneSerialNumber; }

    public int getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(int batteryLevel) { this.batteryLevel = batteryLevel; }

    public LocalDateTime getCheckedAt() { return checkedAt; }
    public void setCheckedAt(LocalDateTime checkedAt) { this.checkedAt = checkedAt; }
}