package com.vitalitsoft.application.usecase.medicalProfessional;


import com.vitalitsoft.application.dto.medicalProfessional.response.MedicalProfessionalResponse;
import com.vitalitsoft.application.mapper.medicalProfesional.MedicalProfessionalMapper;
import com.vitalitsoft.domain.medicalProfessional.gateways.MedicalProfessionalRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetMedicalProfessionalByIdUseCase implements Function<UUID, Mono<MedicalProfessionalResponse>> {
    private final MedicalProfessionalRepository professionalProfileRepository;

    @Override
    public Mono<MedicalProfessionalResponse> apply(UUID uuid) {
        return professionalProfileRepository.findById(uuid)
                .map(MedicalProfessionalMapper::toResponse);
    }
}
