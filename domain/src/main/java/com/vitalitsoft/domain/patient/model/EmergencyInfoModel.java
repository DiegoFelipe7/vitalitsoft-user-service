package com.vitalitsoft.domain.patient.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@With
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class EmergencyInfoModel {
    private String emergencyContactName;
    private String emergencyContactPhone;
    private String relationship;
    private String emergencyNotes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
