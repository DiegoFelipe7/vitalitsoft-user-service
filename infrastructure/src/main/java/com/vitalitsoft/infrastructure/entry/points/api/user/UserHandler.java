package com.vitalitsoft.infrastructure.entry.points.api.user;


import com.vitalitsoft.application.dto.user.request.UserRequest;
import com.vitalitsoft.application.dto.user.response.UserResponse;
import com.vitalitsoft.application.mapper.user.UserMapper;
import com.vitalitsoft.application.usecase.user.GetAllUsersUseCase;
import com.vitalitsoft.application.usecase.user.GetUserByIdUseCase;
import com.vitalitsoft.application.usecase.user.UpdateUserAvatarUseCase;
import com.vitalitsoft.application.usecase.user.UpdateUserUseCase;
import com.vitalitsoft.domain.s3.FileUploadModel;
import com.vitalitsoft.domain.shared.constants.HttpStatus;
import com.vitalitsoft.domain.shared.exception.NexusException;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.user.UserModel;
import com.vitalitsoft.infrastructure.entry.points.api.config.ObjectValidator;
import com.vitalitsoft.infrastructure.entry.points.api.shared.mapper.QueryMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.http.MediaType;
import org.springframework.http.codec.multipart.FilePart;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserHandler {
    private final GetAllUsersUseCase getAllUsersUseCase;
    private final GetUserByIdUseCase getUserByIdUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final UpdateUserAvatarUseCase updateUserAvatarUseCase;
    private final ObjectValidator objectValidator;

    public Mono<ServerResponse> getAllUsers(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getAllUsersUseCase.apply(QueryMapper.mapToQueryParams(request)), PagingResult.class);
    }

    public Mono<ServerResponse> getUserById(ServerRequest request) {
        String id = request.pathVariable("id");
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(getUserByIdUseCase.apply(UUID.fromString(id)), UserResponse.class);
    }

    public Mono<ServerResponse> updateUser(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.bodyToMono(UserRequest.class)
                .flatMap(objectValidator::validate)
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(updateUserUseCase.apply(UUID.fromString(id), ele), UserResponse.class));
    }

    public Mono<ServerResponse> updateUserAvatar(ServerRequest request) {
        String id = request.pathVariable("id");
        return request.multipartData()
                .flatMap(parts -> Mono.justOrEmpty(parts.getFirst("file")).ofType(FilePart.class))
                .switchIfEmpty(Mono.error(new NexusException(NexusException.Type.FILE_NOT_FOUND, HttpStatus.BAD_REQUEST)))
                .flatMap(file -> DataBufferUtils.join(file.content())
                        .map(dataBuffer -> {
                            byte[] bytes = new byte[dataBuffer.readableByteCount()];
                            dataBuffer.read(bytes);
                            DataBufferUtils.release(dataBuffer);
                            return new FileUploadModel(
                                    file.filename(),
                                    file.headers().getContentType().toString(),
                                    bytes.length,
                                    bytes
                            );
                        }))
                .flatMap(ele -> updateUserAvatarUseCase.apply(UUID.fromString(id), ele))
                .flatMap(ele -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(Map.of("avatarUrl", ele)));


    }

}
