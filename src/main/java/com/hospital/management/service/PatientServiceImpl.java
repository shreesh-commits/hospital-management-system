package com.hospital.management.service;
import com.hospital.management.exception.PatientNotFoundException;
import com.hospital.management.dto.PatientDTO;
import com.hospital.management.entity.Patient;
import com.hospital.management.repository.PatientRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    // Constructor Injection
    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // Convert Entity to DTO
    private PatientDTO convertToDTO(Patient patient) {

        PatientDTO dto = new PatientDTO();

        dto.setPatientId(patient.getPatientId());
        dto.setPatientName(patient.getPatientName());
        dto.setAge(patient.getAge());
        dto.setGender(patient.getGender());
        dto.setAdmissionDate(patient.getAdmissionDate());
        dto.setAilment(patient.getAilment());
        dto.setAssignedDoctor(patient.getAssignedDoctor());

        return dto;
    }

    // Convert DTO to Entity
    private Patient convertToEntity(PatientDTO dto) {

        Patient patient = new Patient();

        patient.setPatientName(dto.getPatientName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setAdmissionDate(dto.getAdmissionDate());
        patient.setAilment(dto.getAilment());
        patient.setAssignedDoctor(dto.getAssignedDoctor());

        return patient;
    }

    // Add Patient
    @Override
    public PatientDTO addPatient(PatientDTO patientDTO) {

        validatePatient(patientDTO);

        Patient patient = convertToEntity(patientDTO);

        Patient savedPatient = patientRepository.save(patient);

        return convertToDTO(savedPatient);
    }

    // Display All Patients
    @Override
    @Transactional(readOnly = true)
    public List<PatientDTO> getAllPatients() {

        return patientRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get Patient By ID
    @Override
    @Transactional(readOnly = true)
    public PatientDTO getPatientById(Integer patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new PatientNotFoundException("Patient not found with ID: " + patientId));

        return convertToDTO(patient);
    }

    // Update Patient
    @Override
    public PatientDTO updatePatient(Integer patientId, PatientDTO patientDTO) {

        validatePatient(patientDTO);

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new PatientNotFoundException("Patient not found with ID: " + patientId));

        patient.setPatientName(patientDTO.getPatientName());
        patient.setAge(patientDTO.getAge());
        patient.setGender(patientDTO.getGender());
        patient.setAdmissionDate(patientDTO.getAdmissionDate());
        patient.setAilment(patientDTO.getAilment());
        patient.setAssignedDoctor(patientDTO.getAssignedDoctor());

        Patient updatedPatient = patientRepository.save(patient);

        return convertToDTO(updatedPatient);
    }

    // Delete Patient
    @Override
    public void deletePatient(Integer patientId) {

        if (!patientRepository.existsById(patientId)) {
            throw new PatientNotFoundException("Patient not found with ID: " + patientId);
        }

        patientRepository.deleteById(patientId);
    }

    // Report: Admission Dates
    @Override
    @Transactional(readOnly = true)
    public List<PatientDTO> getPatientsByAdmissionDate(
            LocalDate startDate, LocalDate endDate) {

        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Invalid admission date range");
        }

        return patientRepository
                .findByAdmissionDateBetween(startDate, endDate)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Report: Ailment
    @Override
    @Transactional(readOnly = true)
    public List<PatientDTO> getPatientsByAilment(String ailment) {

        if (ailment == null || ailment.isBlank()) {
            throw new IllegalArgumentException("Ailment cannot be empty");
        }

        return patientRepository
                .findByAilmentContainingIgnoreCase(ailment)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Report: Doctor
    @Override
    @Transactional(readOnly = true)
    public List<PatientDTO> getPatientsByDoctor(String doctorName) {

        if (doctorName == null || doctorName.isBlank()) {
            throw new IllegalArgumentException("Doctor name cannot be empty");
        }

        return patientRepository
                .findByAssignedDoctorIgnoreCase(doctorName)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Patient Count Grouped By Doctor
    @Override
    @Transactional(readOnly = true)
    public List<Object[]> getPatientCountByDoctor() {

        return patientRepository.findAll()
                .stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        Patient::getAssignedDoctor,
                        java.util.stream.Collectors.counting()
                ))
                .entrySet()
                .stream()
                .map(entry -> new Object[]{
                        entry.getKey(),
                        entry.getValue()
                })
                .toList();
    }

    // Business Validations
    private void validatePatient(PatientDTO dto) {

        if (dto.getAge() == null || dto.getAge() < 0 || dto.getAge() > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120");
        }

        if (dto.getAilment() == null || dto.getAilment().isBlank()) {
            throw new IllegalArgumentException("Ailment cannot be empty");
        }

        if (dto.getAssignedDoctor() == null || dto.getAssignedDoctor().isBlank()) {
            throw new IllegalArgumentException("Doctor assignment is required");
        }
    }
}