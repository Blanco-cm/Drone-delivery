package com.example.dronezb.repository;

import com.example.dronezb.model.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicationRepository extends JpaRepository<Medication, Long> {
    List<Medication> findByDroneSerialNumber(String droneSerialNumber);
}