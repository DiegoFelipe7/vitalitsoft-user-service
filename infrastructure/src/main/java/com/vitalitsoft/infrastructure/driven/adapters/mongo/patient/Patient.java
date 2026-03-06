package com.vitalitsoft.infrastructure.driven.adapters.mongo.patient;

import com.vitalitsoft.domain.patient.model.EmergencyInfoModel;
import com.vitalitsoft.domain.patient.model.MedicalInfoModel;
import com.vitalitsoft.domain.patient.model.PersonalInfoModel;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Document(collection = "patients")
public class Patient {
    @Id
    private String id;
    private PersonalInfoModel personalInfo;
    private MedicalInfoModel medicalInfo;
    private List<EmergencyInfoModel> emergencyContacts;
    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;
}
