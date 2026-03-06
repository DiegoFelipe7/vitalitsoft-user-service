package com.vitalitsoft.infrastructure.driven.adapters.r2dbc.medicalProfessional.mapper;


import com.vitalitsoft.domain.medicalProfessional.MedicalProfessionalModel;
import com.vitalitsoft.domain.user.UserModel;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.medicalProfessional.MedicalProfessional;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.user.User;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.user.mapper.UserMapper;

public class MedicalProfessionalMapper {


    private MedicalProfessionalMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static MedicalProfessionalModel mapToModel(MedicalProfessional medicalProfessional) {
        return MedicalProfessionalModel.builder()
                .id(medicalProfessional.getId())
                .medicalLicense(medicalProfessional.getMedicalLicense())
                .licenseCountry(medicalProfessional.getLicenseCountry())
                .licenseExpirationDate(medicalProfessional.getLicenseExpirationDate())
                .yearsOfExperience(medicalProfessional.getYearsOfExperience())
                .professionalBio(medicalProfessional.getProfessionalBio())
                .userModel(UserModel.builder().id(medicalProfessional.getUserId()).build())
                .createdAt(medicalProfessional.getCreatedAt())
                .updatedAt(medicalProfessional.getUpdatedAt())
                .build();
    }

    public static MedicalProfessional mapToEntity(MedicalProfessionalModel medicalProfessionalModel) {
        return MedicalProfessional.builder()
                .id(medicalProfessionalModel.getId())
                .medicalLicense(medicalProfessionalModel.getMedicalLicense())
                .licenseCountry(medicalProfessionalModel.getLicenseCountry())
                .licenseExpirationDate(medicalProfessionalModel.getLicenseExpirationDate())
                .yearsOfExperience(medicalProfessionalModel.getYearsOfExperience())
                .professionalBio(medicalProfessionalModel.getProfessionalBio())
                .userId(medicalProfessionalModel.getUserModel().getId())
                .createdAt(medicalProfessionalModel.getCreatedAt())
                .updatedAt(medicalProfessionalModel.getUpdatedAt())
                .build();
    }

    public static MedicalProfessionalModel mapToModelWithUser(MedicalProfessional medicalProfessional, User user) {
        return MedicalProfessionalModel.builder()
                .id(medicalProfessional.getId())
                .medicalLicense(medicalProfessional.getMedicalLicense())
                .licenseCountry(medicalProfessional.getLicenseCountry())
                .licenseExpirationDate(medicalProfessional.getLicenseExpirationDate())
                .yearsOfExperience(medicalProfessional.getYearsOfExperience())
                .professionalBio(medicalProfessional.getProfessionalBio())
                .userModel(UserMapper.mapToModel(user))
                .createdAt(medicalProfessional.getCreatedAt())
                .updatedAt(medicalProfessional.getUpdatedAt())
                .build();
    }
}
