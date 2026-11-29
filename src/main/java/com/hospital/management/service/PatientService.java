package com.hospital.management.service;

import com.hospital.management.dto.PatientDTO;

import java.time.LocalDate;
import java.util.List;

public interface PatientService {

    PatientDTO addPatient(PatientDTO patientDTO);

    List<PatientDTO> getAllPatients();

    PatientDTO getPatientById(Integer patientId);

    PatientDTO updatePatient(Integer patientId, PatientDTO patientDTO);

    void deletePatient(Integer patientId);

    List<PatientDTO> getPatientsByAdmissionDate(
            LocalDate startDate, LocalDate endDate);

    List<PatientDTO> getPatientsByAilment(String ailment);

    List<PatientDTO> getPatientsByDoctor(String doctorName);

    // Patient count grouped by assigned doctor
    List<Object[]> getPatientCountByDoctor();
}