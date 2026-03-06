package com.vitalitsoft.application.usecase.patient;


import com.vitalitsoft.domain.patient.gateways.PatientRepository;
import com.vitalitsoft.domain.patient.model.PatientModel;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdatePatientUseCase  implements BiFunction<String, PatientModel, Mono<PatientModel>> {
    private final PatientRepository patientRepository;


    @Override
    public Mono<PatientModel> apply(String id, PatientModel patientModel) {
        return patientRepository.findById(id)
                .flatMap(patient -> {

                    //patientModel.setId(existingPatient.getId());
                    //patientModel.setCreatedAt(existingPatient.getCreatedAt());
                    return patientRepository.save(patientModel);
                });
    }
}
