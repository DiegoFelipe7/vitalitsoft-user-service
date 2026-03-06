package com.vitalitsoft.application.usecase.patient;


import com.vitalitsoft.domain.patient.gateways.PatientRepository;
import com.vitalitsoft.domain.patient.model.PatientModel;
import com.vitalitsoft.domain.shared.constants.HttpStatus;
import com.vitalitsoft.domain.shared.exception.NexusException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class CreatePatientUseCase implements Function<PatientModel, Mono<PatientModel>> {
    private final PatientRepository patientRepository;

    @Override
    public Mono<PatientModel> apply(PatientModel patientModel) {
        return patientRepository.findByDocumentNumber(patientModel.getPersonalInfo().getDocumentNumber())
                .flatMap(existing -> Mono.error(new NexusException("EL PACIENTE YA SE ENCUENTRA REGISTRADO", HttpStatus.BAD_REQUEST)))
                .switchIfEmpty(patientRepository.save(patientModel))
                .cast(PatientModel.class);

    }
}
