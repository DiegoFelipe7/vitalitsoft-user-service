package com.vitalitsoft.application.usecase.patient;


import com.vitalitsoft.domain.patient.gateways.PatientRepository;
import com.vitalitsoft.domain.patient.model.PatientModel;
import com.vitalitsoft.domain.shared.constants.HttpStatus;
import com.vitalitsoft.domain.shared.exception.NexusException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetPatientByIdUseCase implements Function<String, Mono<PatientModel>> {
    private final PatientRepository patientRepository;

    @Override
    public Mono<PatientModel> apply(String id) {
        return patientRepository.findById(id)
                .switchIfEmpty(Mono.error(
                        new NexusException("EL PACIENTE CON EL ID" + id + " NO SE ENCUENTRA", HttpStatus.NOT_FOUND)));

    }
}
