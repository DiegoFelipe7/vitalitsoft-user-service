package com.vitalitsoft.infrastructure.entry.points.api.patient;


import com.vitalitsoft.application.dto.patient.request.PatientRequest;
import com.vitalitsoft.application.mapper.patient.PatientMapper;
import com.vitalitsoft.application.usecase.patient.*;
import com.vitalitsoft.domain.patient.model.PatientModel;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.infrastructure.entry.points.api.config.ObjectValidator;
import com.vitalitsoft.infrastructure.entry.points.api.shared.mapper.QueryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
@Component
@RequiredArgsConstructor
public class PatientHandler {
    private final CreatePatientUseCase createPatientUseCase;
    private final GetPatientByIdUseCase getPatientByIdUseCase;
    private final GetAllPatientsUseCase getAllPatientsUseCase;
    private final UpdatePatientUseCase updatePatientUseCase;
    private final DeletePatientUseCase deletePatientUseCase;
    private final GetPatientByDocumentUseCase getPatientByDocumentUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> createPatient(ServerRequest request) {
        return request.bodyToMono(PatientRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(createPatientUseCase.apply(PatientMapper.toModel(ele)), PatientModel.class));
    }

    public Mono<ServerResponse> getPatientById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getPatientByIdUseCase.apply(id), PatientModel.class);
    }

    public Mono<ServerResponse> getAllPatients(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllPatientsUseCase.apply(QueryMapper.mapToQueryParams(request)), PagingResult.class);

    }

    public Mono<ServerResponse> updatePatient(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(PatientRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updatePatientUseCase.apply(id, PatientMapper.toModel(ele)), PatientModel.class));
    }

    public Mono<ServerResponse> deletePatient(ServerRequest request) {
        String id = request.pathVariable("id");
        return deletePatientUseCase.apply(id)
                .then(ServerResponse.noContent().build());
    }

    public Mono<ServerResponse> getPatientByDocument(ServerRequest request) {
        String documentNumber = request.pathVariable("documentNumber");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getPatientByDocumentUseCase.execute(documentNumber), PatientModel.class);

    }


}
