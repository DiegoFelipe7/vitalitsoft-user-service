package com.vitalitsoft.application.usecase.user;


import com.vitalitsoft.application.dto.user.request.UserRequest;
import com.vitalitsoft.application.mapper.user.UserMapper;
import com.vitalitsoft.domain.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class CreateUserUseCase implements Function<UserRequest, Mono<Void>> {

    private final UserRepository userRepository;

    @Override
    public Mono<Void> apply(UserRequest userRequest) {
        return userRepository.save(UserMapper.toUserModel(userRequest)).then();
    }
}
