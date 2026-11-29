package com.hospital.management.controller;
import java.util.Map;
import java.util.HashMap;
import com.hospital.management.dto.PatientDTO;
import com.hospital.management.service.PatientService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    private final PatientService patientService;

    // Constructor Injection
    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // 1. Patient Add
    @PostMapping
    public ResponseEntity<PatientDTO> addPatient(
            @Valid @RequestBody PatientDTO patientDTO) {

        PatientDTO savedPatient = patientService.addPatient(patientDTO);

        return new ResponseEntity<>(savedPatient, HttpStatus.CREATED);
    }

    // 2. Patient Display
    @GetMapping
    public ResponseEntity<List<PatientDTO>> getAllPatients() {

        return ResponseEntity.ok(patientService.getAllPatients());
    }

    // 3. Patient Get By ID
    @GetMapping("/{patientId}")
    public ResponseEntity<PatientDTO> getPatientById(
            @PathVariable Integer patientId) {

        return ResponseEntity.ok(
                patientService.getPatientById(patientId));
    }

    // 4. Patient Update
    @PutMapping("/{patientId}")
    public ResponseEntity<PatientDTO> updatePatient(
            @PathVariable Integer patientId,
            @Valid @RequestBody PatientDTO patientDTO) {

        PatientDTO updatedPatient =
                patientService.updatePatient(patientId, patientDTO);

        return ResponseEntity.ok(updatedPatient);
    }

    // 5. Patient Delete
    @DeleteMapping("/{patientId}")
    public ResponseEntity<Void> deletePatient(
            @PathVariable Integer patientId) {

        patientService.deletePatient(patientId);

        return ResponseEntity.noContent().build();
    }

    // 6. Report: Admissions Between Dates
    @GetMapping("/reports/admissions")
    public ResponseEntity<List<PatientDTO>> getPatientsByAdmissionDate(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {

        return ResponseEntity.ok(
                patientService.getPatientsByAdmissionDate(start, end));
    }

    // 7. Report: Ailment
    @GetMapping("/reports/ailment")
    public ResponseEntity<List<PatientDTO>> getPatientsByAilment(
            @RequestParam String ailment) {

        return ResponseEntity.ok(
                patientService.getPatientsByAilment(ailment));
    }

    // 8. Report: Doctor
    @GetMapping("/reports/doctor")
    public ResponseEntity<List<PatientDTO>> getPatientsByDoctor(
            @RequestParam String doctor) {

        return ResponseEntity.ok(
                patientService.getPatientsByDoctor(doctor));
    }

    // Report: Patient Count Grouped By Doctor
    @GetMapping("/reports/doctor-count")
    public ResponseEntity<List<Map<String, Object>>> getPatientCountByDoctor() {

        List<Map<String, Object>> result = patientService.getPatientCountByDoctor()
                .stream()
                .map(row -> {
                    Map<String, Object> data = new HashMap<>();
                    data.put("doctor", row[0]);
                    data.put("patientCount", row[1]);
                    return data;
                })
                .toList();

        return ResponseEntity.ok(result);
    }
}