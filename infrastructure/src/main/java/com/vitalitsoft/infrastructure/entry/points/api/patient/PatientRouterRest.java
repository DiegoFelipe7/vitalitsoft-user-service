package com.vitalitsoft.infrastructure.entry.points.api.patient;

import com.vitalitsoft.application.dto.patient.request.PatientRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class PatientRouterRest {
    private static final String PATIENT_ID_ROUTE = "patients/{id}";

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/patients",
                    method = RequestMethod.POST,
                    beanClass = PatientHandler.class,
                    beanMethod = "createPatient",
                    operation = @Operation(
                            operationId = "createPatient",
                            summary = "Crear un nuevo paciente",
                            requestBody = @RequestBody(
                                    description = "Datos del paciente a crear",
                                    required = true,
                                    content = @io.swagger.v3.oas.annotations.media.Content(
                                            mediaType = "application/json",
                                            schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = PatientRequest.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Paciente creado exitosamente"
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Datos de entrada inválidos"
                                    ),
                                    @ApiResponse(
                                            responseCode = "500",
                                            description = "Error interno del servidor"
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/patients/{id}",
                    method = RequestMethod.GET,
                    beanClass = PatientHandler.class,
                    beanMethod = "getPatientById",
                    operation = @Operation(
                            operationId = "getPatientById",
                            summary = "Obtener paciente por ID",
                            parameters = {
                                    @Parameter(name = "id", in = ParameterIn.PATH, required = true)
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Paciente encontrado"
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Paciente no encontrado"
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/patients",
                    method = RequestMethod.GET,
                    beanClass = PatientHandler.class,
                    beanMethod = "getAllPatients",
                    operation = @Operation(
                            operationId = "getAllPatients",
                            summary = "Obtener todos los pacientes",
                            responses = {
                                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                                            responseCode = "200",
                                            description = "Listado de pacientes"
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/patients/{id}",
                    method = RequestMethod.PUT,
                    beanClass = PatientHandler.class,
                    beanMethod = "updatePatient",
                    operation = @Operation(
                            operationId = "updatePatient",
                            summary = "Actualizar paciente por ID",
                            parameters = {
                                    @Parameter(name = "id", in = ParameterIn.PATH, required = true)
                            },
                            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                                    description = "Datos del paciente a actualizar",
                                    required = true,
                                    content = @io.swagger.v3.oas.annotations.media.Content(
                                            mediaType = "application/json",
                                            schema = @io.swagger.v3.oas.annotations.media.Schema(implementation = PatientRequest.class)
                                    )
                            ),
                            responses = {
                                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                                            responseCode = "200",
                                            description = "Paciente actualizado exitosamente"
                                    ),
                                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                                            responseCode = "404",
                                            description = "Paciente no encontrado"
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/patients/{id}",
                    method = RequestMethod.DELETE,
                    beanClass = PatientHandler.class,
                    beanMethod = "deletePatient",
                    operation = @Operation(
                            operationId = "deletePatient",
                            summary = "Eliminar paciente por ID",
                            parameters = {
                                    @Parameter(name = "id", in = ParameterIn.PATH, required = true)
                            },
                            responses = {
                                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                                            responseCode = "200",
                                            description = "Paciente eliminado exitosamente"
                                    ),
                                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                                            responseCode = "404",
                                            description = "Paciente no encontrado"
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/patients/document/{documentNumber}",
                    method = RequestMethod.GET,
                    beanClass = PatientHandler.class,
                    beanMethod = "getPatientByDocument",
                    operation = @Operation(
                            operationId = "getPatientByDocument",
                            summary = "Obtener paciente por número de documento",
                            parameters = {
                                    @Parameter(name = "documentNumber", in = ParameterIn.PATH, required = true)
                            },
                            responses = {
                                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                                            responseCode = "200",
                                            description = "Paciente encontrado"
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Paciente no encontrado"
                                    )
                            }
                    )
            )
    })

    public RouterFunction<ServerResponse> patientRoutes(PatientHandler handler) {
        return route(POST("patients"), handler::createPatient)
                .andRoute(GET(PATIENT_ID_ROUTE), handler::getPatientById)
                .andRoute(GET("patients"), handler::getAllPatients)
                .andRoute(PUT(PATIENT_ID_ROUTE), handler::updatePatient)
                .andRoute(DELETE(PATIENT_ID_ROUTE), handler::deletePatient)
                .andRoute(GET("patients/document/{documentNumber}"), handler::getPatientByDocument);
    }
}
