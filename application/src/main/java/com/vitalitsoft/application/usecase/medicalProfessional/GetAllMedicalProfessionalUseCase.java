package com.vitalitsoft.application.usecase.medicalProfessional;


import com.vitalitsoft.application.dto.medicalProfessional.response.MedicalProfessionalResponse;
import com.vitalitsoft.application.mapper.medicalProfesional.MedicalProfessionalMapper;
import com.vitalitsoft.domain.medicalProfessional.gateways.MedicalProfessionalRepository;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllMedicalProfessionalUseCase implements Function<QueryParams, Mono<PagingResult<MedicalProfessionalResponse>>> {
    private final MedicalProfessionalRepository professionalProfileRepository;

    @Override
    public Mono<PagingResult<MedicalProfessionalResponse>> apply(QueryParams queryParams) {
        return professionalProfileRepository.findAll(queryParams)
                .map(pagingResult -> pagingResult.withNewContent(pagingResult.content().stream().map(MedicalProfessionalMapper::toResponse).toList()));
    }
}
