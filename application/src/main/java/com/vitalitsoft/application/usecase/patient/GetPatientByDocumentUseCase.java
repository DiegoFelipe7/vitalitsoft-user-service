package com.vitalitsoft.application.usecase.patient;


import com.vitalitsoft.domain.patient.gateways.PatientRepository;
import com.vitalitsoft.domain.patient.model.PatientModel;
import com.vitalitsoft.domain.shared.constants.HttpStatus;
import com.vitalitsoft.domain.shared.exception.NexusException;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class GetPatientByDocumentUseCase {
    private final PatientRepository patientRepository;

    public Mono<PatientModel> execute(String documentNumber) {
        return patientRepository.findByDocumentNumber(documentNumber)
                .switchIfEmpty(Mono.error(
                        new NexusException("PACIENTE NO ENCONTRADO" , HttpStatus.NOT_FOUND)));
    }
}
