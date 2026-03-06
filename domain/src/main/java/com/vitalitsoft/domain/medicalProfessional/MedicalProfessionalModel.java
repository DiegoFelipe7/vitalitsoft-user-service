package com.vitalitsoft.domain.medicalProfessional;

import com.vitalitsoft.domain.user.UserModel;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@With
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MedicalProfessionalModel {
    private UUID id;
    private String medicalLicense;
    private String licenseCountry;
    private LocalDate licenseExpirationDate;
    private Integer yearsOfExperience;
    private String professionalBio;
    private UserModel userModel;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
