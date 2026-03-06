package com.vitalitsoft.application.usecase.medicalProfessional;


import com.vitalitsoft.application.dto.medicalProfessional.request.MedicalProfessionalRequest;
import com.vitalitsoft.application.dto.medicalProfessional.response.MedicalProfessionalResponse;
import com.vitalitsoft.application.mapper.medicalProfesional.MedicalProfessionalMapper;
import com.vitalitsoft.domain.medicalProfessional.MedicalProfessionalModel;
import com.vitalitsoft.domain.medicalProfessional.gateways.MedicalProfessionalRepository;
import com.vitalitsoft.domain.shared.constants.HttpStatus;
import com.vitalitsoft.domain.shared.exception.NexusException;
import com.vitalitsoft.domain.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class CreateMedicalProfessionalUseCase implements Function<MedicalProfessionalRequest, Mono<MedicalProfessionalResponse>> {

    private final MedicalProfessionalRepository medicalProfessionalRepository;
    private final UserRepository userRepository;

    @Override
    public Mono<MedicalProfessionalResponse> apply(MedicalProfessionalRequest professionalRequest) {
        return userRepository.findById(professionalRequest.getUserId())
                .flatMap(user -> {
                    MedicalProfessionalModel model = MedicalProfessionalMapper.toModel(professionalRequest);
                    return medicalProfessionalRepository
                            .findByMedicalLicense(professionalRequest.getMedicalLicense())
                            .flatMap(existing ->
                                    Mono.error(new NexusException(
                                            NexusException.Type.LICENCE_ALREADY_EXISTS,
                                            HttpStatus.CONFLICT
                                    ))
                            )
                            .switchIfEmpty(medicalProfessionalRepository.save(model))
                            .cast(MedicalProfessionalResponse.class);
                });

    }
}
