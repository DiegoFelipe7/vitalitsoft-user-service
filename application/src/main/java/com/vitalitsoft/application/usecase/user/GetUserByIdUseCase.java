package com.vitalitsoft.application.usecase.user;

import com.vitalitsoft.application.dto.user.response.UserResponse;
import com.vitalitsoft.application.mapper.user.UserMapper;
import com.vitalitsoft.domain.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class GetUserByIdUseCase implements Function<UUID, Mono<UserResponse>> {
    private final UserRepository userRepository;

    @Override
    public Mono<UserResponse> apply(UUID uuid) {
        return userRepository.findById(uuid)
                .map(UserMapper::toResponse);
    }
}
