package com.vitalitsoft.domain.medicalProfessional.gateways;


import com.vitalitsoft.domain.medicalProfessional.MedicalProfessionalModel;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface MedicalProfessionalRepository {
    Mono<PagingResult<MedicalProfessionalModel>> findAll(QueryParams queryParams);

    Mono<MedicalProfessionalModel> save(MedicalProfessionalModel professionalProfileModel);

    Mono<MedicalProfessionalModel> update(UUID id, MedicalProfessionalModel professionalProfileModel);

    Mono<MedicalProfessionalModel> findById(UUID id);

    Mono<MedicalProfessionalModel> findByMedicalLicense(String licenseNumber);
}
