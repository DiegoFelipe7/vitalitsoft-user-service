package com.vitalitsoft.domain.patient.gateways;

import com.vitalitsoft.domain.patient.model.PatientModel;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;

import reactor.core.publisher.Mono;

import java.util.List;

public interface PatientRepository {
    Mono<PatientModel> save(PatientModel patient);
    Mono<PatientModel> findById(String id);
    Mono<PagingResult<PatientModel>> findAll(QueryParams queryParams);
    Mono<PatientModel> findByDocumentNumber(String documentNumber);
    Mono<List<PatientModel>> findAllByDocumentNumber(String documentNumber);
    Mono<Void> deleteById(String id);
}
