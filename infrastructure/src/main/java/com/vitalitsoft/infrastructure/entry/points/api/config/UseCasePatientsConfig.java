package com.vitalitsoft.infrastructure.entry.points.api.config;

import com.vitalitsoft.application.usecase.patient.*;
import com.vitalitsoft.domain.patient.gateways.PatientRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasePatientsConfig {

    @Bean
    public CreatePatientUseCase createPatientUseCase(PatientRepository patientRepository) {
        return new CreatePatientUseCase(patientRepository);
    }

    @Bean
    public GetPatientByIdUseCase getPatientByIdUseCase(PatientRepository patientRepository) {
        return new GetPatientByIdUseCase(patientRepository);
    }

    @Bean
    public GetAllPatientsUseCase getAllPatientsUseCase(PatientRepository patientRepository) {
        return new GetAllPatientsUseCase(patientRepository);
    }

    @Bean
    public UpdatePatientUseCase updatePatientUseCase(PatientRepository patientRepository) {
        return new UpdatePatientUseCase(patientRepository);
    }

    @Bean
    public DeletePatientUseCase deletePatientUseCase(PatientRepository patientRepository) {
        return new DeletePatientUseCase(patientRepository);
    }

    @Bean
    public GetPatientByDocumentUseCase getPatientByDocumentUseCase(PatientRepository patientRepository) {
        return new GetPatientByDocumentUseCase(patientRepository);
    }
}
