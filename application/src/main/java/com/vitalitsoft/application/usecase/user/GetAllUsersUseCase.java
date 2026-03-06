package com.vitalitsoft.application.usecase.user;


import com.vitalitsoft.application.dto.user.response.UserResponse;
import com.vitalitsoft.application.mapper.user.UserMapper;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;
import com.vitalitsoft.domain.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@RequiredArgsConstructor
public class GetAllUsersUseCase implements Function<QueryParams, Mono<PagingResult<UserResponse>>> {
    private final UserRepository userRepository;

    @Override
    public Mono<PagingResult<UserResponse>> apply(QueryParams queryParams) {
        return userRepository.findAll(queryParams)
                .map(pagingResult -> pagingResult.withNewContent(pagingResult.content().stream().map(UserMapper::toResponse).toList()));

    }
}
