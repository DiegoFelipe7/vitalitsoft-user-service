package com.vitalitsoft.infrastructure.entry.points.api.medicalProfessional;

import com.vitalitsoft.application.dto.medicalProfessional.request.MedicalProfessionalRequest;
import com.vitalitsoft.application.dto.medicalProfessional.response.MedicalProfessionalResponse;
import com.vitalitsoft.application.usecase.medicalProfessional.CreateMedicalProfessionalUseCase;
import com.vitalitsoft.application.usecase.medicalProfessional.GetAllMedicalProfessionalUseCase;
import com.vitalitsoft.application.usecase.medicalProfessional.GetMedicalProfessionalByIdUseCase;
import com.vitalitsoft.application.usecase.medicalProfessional.UpdateMedicalProfessionalUseCase;
import com.vitalitsoft.infrastructure.entry.points.api.config.ObjectValidator;
import com.vitalitsoft.infrastructure.entry.points.api.shared.mapper.QueryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class MedicalProfessionalHandler {
    private final GetMedicalProfessionalByIdUseCase getMedicalProfessionalByIdUseCase;
    private final GetAllMedicalProfessionalUseCase getAllMedicalProfessionalUseCase;
    private final CreateMedicalProfessionalUseCase createMedicalProfessionalUseCase;
    private final UpdateMedicalProfessionalUseCase updateMedicalProfessionalUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> getMedicalProfessionalById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getMedicalProfessionalByIdUseCase.apply(UUID.fromString(id)), MedicalProfessionalResponse.class);
    }

    public Mono<ServerResponse> getAllMedicalProfessional(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllMedicalProfessionalUseCase.apply(QueryMapper.mapToQueryParams(request)), MedicalProfessionalResponse.class);
    }

    public Mono<ServerResponse> createMedicalProfessional(ServerRequest request) {
        return request.bodyToMono(MedicalProfessionalRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createMedicalProfessionalUseCase.apply(ele), MedicalProfessionalResponse.class));
    }

    public Mono<ServerResponse> updateMedicalProfessional(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(MedicalProfessionalRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateMedicalProfessionalUseCase.apply(ele, UUID.fromString(id)), MedicalProfessionalResponse.class));
    }
}
