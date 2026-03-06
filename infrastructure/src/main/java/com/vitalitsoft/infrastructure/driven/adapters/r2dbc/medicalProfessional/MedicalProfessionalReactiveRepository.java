package com.vitalitsoft.infrastructure.driven.adapters.r2dbc.medicalProfessional;

import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface MedicalProfessionalReactiveRepository extends ReactiveCrudRepository<MedicalProfessional, UUID>,
        ReactiveQueryByExampleExecutor<MedicalProfessional>,
        ReactiveSortingRepository<MedicalProfessional, UUID> {

    Mono<MedicalProfessional> findByUserId(UUID userId);
    Mono<MedicalProfessional> findByMedicalLicense(String licenseNumber);
}
