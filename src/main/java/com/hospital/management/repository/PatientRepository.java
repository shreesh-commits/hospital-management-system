package com.hospital.management.repository;

import com.hospital.management.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {

    // Find patients admitted between two dates
    List<Patient> findByAdmissionDateBetween(
            LocalDate startDate, LocalDate endDate);

    // Find patients by ailment (case-insensitive partial search)
    List<Patient> findByAilmentContainingIgnoreCase(String ailment);

    // Find patients by doctor name (case-insensitive)
    List<Patient> findByAssignedDoctorIgnoreCase(String doctorName);
}