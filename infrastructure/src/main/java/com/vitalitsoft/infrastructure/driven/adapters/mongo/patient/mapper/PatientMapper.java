package com.vitalitsoft.infrastructure.driven.adapters.mongo.patient.mapper;


import com.vitalitsoft.domain.patient.model.PatientModel;
import com.vitalitsoft.infrastructure.driven.adapters.mongo.patient.Patient;

public final class PatientMapper {

    private PatientMapper() {
        throw new IllegalStateException("Utility class");
    }

    public static PatientModel mapToModel(Patient entity) {
        return PatientModel.builder()
                .id(entity.getId())
                .personalInfo(entity.getPersonalInfo())
                .medicalInfo(entity.getMedicalInfo())
                .emergencyContacts(entity.getEmergencyContacts())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public static Patient mapToEntity(PatientModel model) {
        return Patient.builder()
                .id(model.getId())
                .personalInfo(model.getPersonalInfo())
                .medicalInfo(model.getMedicalInfo())
                .emergencyContacts(model.getEmergencyContacts())
                .createdAt(model.getCreatedAt())
                .updatedAt(model.getUpdatedAt())
                .build();
    }
}
