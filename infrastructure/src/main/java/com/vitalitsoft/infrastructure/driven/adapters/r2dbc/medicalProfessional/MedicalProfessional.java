package com.vitalitsoft.infrastructure.driven.adapters.r2dbc.medicalProfessional;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Table(name = "medical_professionals")
public class MedicalProfessional {
    @Id
    private UUID id;
    private String medicalLicense;
    private String licenseCountry;
    private LocalDate licenseExpirationDate;
    private Integer yearsOfExperience;
    private String professionalBio;
    private UUID userId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
