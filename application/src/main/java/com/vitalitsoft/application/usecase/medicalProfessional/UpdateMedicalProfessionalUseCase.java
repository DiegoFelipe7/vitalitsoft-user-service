package com.vitalitsoft.application.usecase.medicalProfessional;


import com.vitalitsoft.application.dto.medicalProfessional.request.MedicalProfessionalRequest;
import com.vitalitsoft.application.dto.medicalProfessional.response.MedicalProfessionalResponse;
import com.vitalitsoft.application.mapper.medicalProfesional.MedicalProfessionalMapper;
import com.vitalitsoft.domain.medicalProfessional.MedicalProfessionalModel;
import com.vitalitsoft.domain.medicalProfessional.gateways.MedicalProfessionalRepository;
import com.vitalitsoft.domain.shared.constants.HttpStatus;
import com.vitalitsoft.domain.shared.exception.NexusException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateMedicalProfessionalUseCase implements BiFunction<MedicalProfessionalRequest, UUID, Mono<MedicalProfessionalResponse>> {
    private final MedicalProfessionalRepository professionalProfileRepository;

    @Override
    public Mono<MedicalProfessionalResponse> apply(MedicalProfessionalRequest medicalProfessionalRequest, UUID id) {
        return professionalProfileRepository.findById(id)
                .flatMap(professional -> {
                    MedicalProfessionalModel professionalModel = professional.withId(professional.getId())
                    .withMedicalLicense(medicalProfessionalRequest.getMedicalLicense())
                    .withLicenseCountry(medicalProfessionalRequest.getLicenseCountry())
                    .withLicenseExpirationDate(medicalProfessionalRequest.getLicenseExpirationDate())
                    .withYearsOfExperience(medicalProfessionalRequest.getYearsOfExperience())
                    .withProfessionalBio(medicalProfessionalRequest.getProfessionalBio());
                    return professionalProfileRepository.save(professionalModel);
                })
                .map(MedicalProfessionalMapper::toResponse);
    }
}
