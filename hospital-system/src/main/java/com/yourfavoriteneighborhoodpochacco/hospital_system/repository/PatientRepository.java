package com.yourfavoriteneighborhoodpochacco.hospital_system.repository;

import com.yourfavoriteneighborhoodpochacco.hospital_system.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>{}