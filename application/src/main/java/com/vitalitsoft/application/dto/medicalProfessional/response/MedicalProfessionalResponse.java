package com.vitalitsoft.application.dto.medicalProfessional.response;

import com.vitalitsoft.application.dto.user.response.UserResponse;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class MedicalProfessionalResponse {
    private UUID id;
    private String medicalLicense;
    private String licenseCountry;
    private LocalDate licenseExpirationDate;
    private Integer yearsOfExperience;
    private String professionalBio;
    private UserResponse user;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
