package com.vitalitsoft.application.usecase.patient;


import com.vitalitsoft.domain.patient.gateways.PatientRepository;
import com.vitalitsoft.domain.patient.model.PatientModel;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllPatientsUseCase implements Function<QueryParams, Mono<PagingResult<PatientModel>>> {
    private final PatientRepository patientRepository;
    
    @Override
    public Mono<PagingResult<PatientModel>> apply(QueryParams queryParams) {
        return patientRepository.findAll(queryParams);
    }
}
