package com.vitalitsoft.infrastructure.entry.points.api.medicalProfessional;

import com.vitalitsoft.application.dto.medicalProfessional.request.MedicalProfessionalRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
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
public class MedicalProfessionalRouterRest {

        @Bean
        @RouterOperations({
                @RouterOperation(
                        path = "/medical-professional/{id}",
                        method = RequestMethod.GET,
                        beanClass = MedicalProfessionalHandler.class,
                        beanMethod = "getMedicalProfessionalById",
                        operation = @Operation(
                                operationId = "getMedicalProfessionalById",
                                summary = "Obtener profesional médico por ID",
                                description = "Retorna la información de un profesional médico específico por su identificador único.",
                                tags = {"Profesional Médico"},
                                parameters = {
                                        @Parameter(
                                                name = "id",
                                                description = "ID único del profesional médico",
                                                required = true,
                                                in = ParameterIn.PATH,
                                                schema = @Schema(type = "string")
                                        )
                                },
                                responses = {
                                        @ApiResponse(
                                                responseCode = "200",
                                                description = "Profesional médico encontrado"
                                        ),
                                        @ApiResponse(
                                                responseCode = "404",
                                                description = "Profesional médico no encontrado"
                                        ),
                                        @ApiResponse(
                                                responseCode = "500",
                                                description = "Error interno del servidor"
                                        )
                                }
                        )
                ),
                @RouterOperation(
                        path = "/medical-professional",
                        method = RequestMethod.GET,
                        beanClass = MedicalProfessionalHandler.class,
                        beanMethod = "getAllMedicalProfessional",
                        operation = @Operation(
                                operationId = "getAllMedicalProfessional",
                                summary = "Obtener todos los profesionales médicos",
                                description = "Retorna el listado completo de profesionales médicos registrados en el sistema.",
                                tags = {"Profesional Médico"},
                                responses = {
                                        @ApiResponse(
                                                responseCode = "200",
                                                description = "Listado de profesionales médicos retornado correctamente"
                                        ),
                                        @ApiResponse(
                                                responseCode = "500",
                                                description = "Error interno del servidor"
                                        )
                                }
                        )
                ),
                @RouterOperation(
                        path = "/medical-professional",
                        method = RequestMethod.POST,
                        beanClass = MedicalProfessionalHandler.class,
                        beanMethod = "createMedicalProfessional",
                        operation = @Operation(
                                operationId = "createMedicalProfessional",
                                summary = "Crear un nuevo profesional médico",
                                description = "Crea un nuevo profesional médico en el sistema.",
                                tags = {"Profesional Médico"},
                                requestBody = @RequestBody(
                                        description = "Datos del profesional médico a crear",
                                        required = true,
                                        content = @Content(
                                                mediaType = "application/json",
                                                schema = @Schema(implementation = MedicalProfessionalRequest.class)
                                        )
                                ),
                                responses = {
                                        @ApiResponse(
                                                responseCode = "200",
                                                description = "Profesional médico creado exitosamente"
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
                        path = "/medical-professional/{id}",
                        method = RequestMethod.PUT,
                        beanClass = MedicalProfessionalHandler.class,
                        beanMethod = "updateMedicalProfessional",
                        operation = @Operation(
                                operationId = "updateMedicalProfessional",
                                summary = "Actualizar profesional médico por ID",
                                description = "Actualiza los datos de un profesional médico existente.",
                                tags = {"Profesional Médico"},
                                parameters = {
                                        @Parameter(
                                                name = "id",
                                                description = "ID único del profesional médico a actualizar",
                                                required = true,
                                                in = ParameterIn.PATH,
                                                schema = @Schema(type = "string")
                                        )
                                },
                                requestBody = @RequestBody(
                                        description = "Datos a actualizar del profesional médico",
                                        required = true,
                                        content = @Content(
                                                mediaType = "application/json",
                                                schema = @Schema(implementation = MedicalProfessionalRequest.class)
                                        )
                                ),
                                responses = {
                                        @ApiResponse(
                                                responseCode = "200",
                                                description = "Profesional médico actualizado exitosamente"
                                        ),
                                        @ApiResponse(
                                                responseCode = "404",
                                                description = "Profesional médico no encontrado"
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
                )
        })
    public RouterFunction<ServerResponse> medicalProfessionalRouterFunction(MedicalProfessionalHandler handler) {
        return route(GET("medical-professional/{id}"), handler::getMedicalProfessionalById)
                .and(route(GET("medical-professional"), handler::getAllMedicalProfessional))
                .and(route(POST("medical-professional"), handler::createMedicalProfessional))
                .and(route(PUT("medical-professional/{id}"), handler::updateMedicalProfessional));
    }
}
