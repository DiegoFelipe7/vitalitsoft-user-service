package com.vitalitsoft.application.mapper.medicalProfesional;


import com.vitalitsoft.application.dto.medicalProfessional.request.MedicalProfessionalRequest;
import com.vitalitsoft.application.dto.medicalProfessional.response.MedicalProfessionalResponse;
import com.vitalitsoft.application.mapper.user.UserMapper;
import com.vitalitsoft.domain.medicalProfessional.MedicalProfessionalModel;
import com.vitalitsoft.domain.user.UserModel;

import java.time.LocalDateTime;

public final class MedicalProfessionalMapper {

    private MedicalProfessionalMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static MedicalProfessionalModel toModel(MedicalProfessionalRequest request) {
        return MedicalProfessionalModel.builder()
                .medicalLicense(request.getMedicalLicense())
                .licenseCountry(request.getLicenseCountry())
                .licenseExpirationDate(request.getLicenseExpirationDate())
                .yearsOfExperience(request.getYearsOfExperience())
                .professionalBio(request.getProfessionalBio())
                .userModel(UserModel.builder().id(request.getUserId()).build())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    public static MedicalProfessionalResponse toResponse(MedicalProfessionalModel model) {
        return MedicalProfessionalResponse.builder()
                .id(model.getId())
                .medicalLicense(model.getMedicalLicense())
                .licenseCountry(model.getLicenseCountry())
                .licenseExpirationDate(model.getLicenseExpirationDate())
                .yearsOfExperience(model.getYearsOfExperience())
                .professionalBio(model.getProfessionalBio())
                .user(UserMapper.toResponse(model.getUserModel()))
                .createdAt(model.getCreatedAt())
                .updatedAt(model.getUpdatedAt())
                .build();
    }


}
