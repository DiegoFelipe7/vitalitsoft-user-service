package com.vitalitsoft.infrastructure.driven.adapters.mongo.patient;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface PatientDBRepository extends ReactiveMongoRepository<Patient, String>, ReactiveQueryByExampleExecutor<Patient> {
    Flux<Patient> findByPersonalInfoDocumentNumberStartingWithIgnoreCase(String value); //TODO: revisar si es necesario el ignore case
    Mono<Patient> findByPersonalInfoDocumentNumber(String documentNumber);
}
