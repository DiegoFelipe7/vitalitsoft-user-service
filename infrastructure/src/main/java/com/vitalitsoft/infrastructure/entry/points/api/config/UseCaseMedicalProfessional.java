package com.vitalitsoft.infrastructure.entry.points.api.config;


import com.vitalitsoft.application.usecase.medicalProfessional.CreateMedicalProfessionalUseCase;
import com.vitalitsoft.application.usecase.medicalProfessional.GetAllMedicalProfessionalUseCase;
import com.vitalitsoft.application.usecase.medicalProfessional.GetMedicalProfessionalByIdUseCase;
import com.vitalitsoft.application.usecase.medicalProfessional.UpdateMedicalProfessionalUseCase;
import com.vitalitsoft.domain.medicalProfessional.gateways.MedicalProfessionalRepository;
import com.vitalitsoft.domain.user.gateways.UserRepository;
import com.vitalitsoft.infrastructure.driven.adapters.s3.adapter.S3Adapter;
import com.vitalitsoft.infrastructure.driven.adapters.s3.config.model.S3ConnectionProperties;
import com.vitalitsoft.infrastructure.driven.adapters.s3.operations.S3Operations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseMedicalProfessional {

    @Bean
    public CreateMedicalProfessionalUseCase createMedicalProfessionalUseCase(
            MedicalProfessionalRepository medicalProfessionalRepository,
            UserRepository userRepository) {
        return new CreateMedicalProfessionalUseCase(medicalProfessionalRepository, userRepository);
    }

    @Bean
    public GetMedicalProfessionalByIdUseCase getMedicalProfessionalUseCase(
            MedicalProfessionalRepository medicalProfessionalRepository) {
        return new GetMedicalProfessionalByIdUseCase(medicalProfessionalRepository);
    }

    @Bean
    public GetAllMedicalProfessionalUseCase getAllMedicalProfessionalUseCase(
            MedicalProfessionalRepository medicalProfessionalRepository) {
        return new GetAllMedicalProfessionalUseCase(medicalProfessionalRepository);
    }

    @Bean
    public UpdateMedicalProfessionalUseCase updateMedicalProfessionalUseCase(
            MedicalProfessionalRepository medicalProfessionalRepository) {
        return new UpdateMedicalProfessionalUseCase(medicalProfessionalRepository);
    }


}
