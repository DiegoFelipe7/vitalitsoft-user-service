package com.vitalitsoft.application.usecase.user;


import com.vitalitsoft.application.dto.user.request.UserRequest;
import com.vitalitsoft.application.dto.user.response.UserResponse;
import com.vitalitsoft.application.mapper.user.UserMapper;
import com.vitalitsoft.domain.user.UserModel;
import com.vitalitsoft.domain.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.BiFunction;

@RequiredArgsConstructor
public class UpdateUserUseCase implements BiFunction<UUID, UserRequest, Mono<UserResponse>> {
    private final UserRepository userRepository;

    @Override
    public Mono<UserResponse> apply(UUID id, UserRequest userRequest) {
        return userRepository.findById(id)
                .flatMap(user -> {
                    UserModel userModel = user.withId(id)
                            .withFirstName(userRequest.getFirstName())
                            .withLastName(userRequest.getLastName())
                            .withPhoneNumber(userRequest.getPhoneNumber());

                    return userRepository.save(userModel);
                }).map(UserMapper::toResponse);

    }
}
