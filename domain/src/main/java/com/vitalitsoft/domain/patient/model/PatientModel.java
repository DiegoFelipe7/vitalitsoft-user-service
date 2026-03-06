package com.vitalitsoft.domain.patient.model;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@With
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class PatientModel {
    private String id;
    private PersonalInfoModel personalInfo;
    private MedicalInfoModel medicalInfo;
    private List<EmergencyInfoModel> emergencyContacts;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
