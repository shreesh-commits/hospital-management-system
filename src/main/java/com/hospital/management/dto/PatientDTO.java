package com.hospital.management.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class PatientDTO {

    private Integer patientId;

    @NotBlank(message = "Patient name is required")
    @Size(max = 100, message = "Patient name cannot exceed 100 characters")
    @Pattern(
            regexp = "^[\\p{L}]+(?:[ '\\-][\\p{L}]+)*$",
            message = "Patient name must contain only letters, spaces, hyphens or apostrophes"
    )
    private String patientName;

    @NotNull(message = "Age is required")
    @Min(value = 0, message = "Age cannot be less than 0")
    @Max(value = 120, message = "Age cannot exceed 120")
    private Integer age;

    @NotBlank(message = "Gender is required")
    @Size(max = 10, message = "Gender cannot exceed 10 characters")
    private String gender;

    @NotNull(message = "Admission date is required")
    @PastOrPresent(message = "Admission date cannot be in the future")
    private LocalDate admissionDate;

    @NotBlank(message = "Ailment is required")
    @Size(max = 255, message = "Ailment cannot exceed 255 characters")
    private String ailment;

    @NotBlank(message = "Assigned doctor is required")
    @Size(max = 100, message = "Doctor name cannot exceed 100 characters")
    @Pattern(
            regexp = "^(?i)(?:Dr\\.?\\s+)?[\\p{L}]+(?:[ .'-][\\p{L}]+)*$",
            message = "Doctor name must contain only letters, spaces, hyphens or apostrophes"
    )
    private String assignedDoctor;

    public PatientDTO() {
    }

    public Integer getPatientId() {
        return patientId;
    }

    public void setPatientId(Integer patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String getAilment() {
        return ailment;
    }

    public void setAilment(String ailment) {
        this.ailment = ailment;
    }

    public String getAssignedDoctor() {
        return assignedDoctor;
    }

    public void setAssignedDoctor(String assignedDoctor) {
        this.assignedDoctor = assignedDoctor;
    }
}