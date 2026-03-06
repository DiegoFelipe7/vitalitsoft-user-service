package com.vitalitsoft.domain.user.gateways;



import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;
import com.vitalitsoft.domain.user.UserModel;
import reactor.core.publisher.Mono;

import java.util.UUID;


public interface UserRepository {
    Mono<UserModel> save(UserModel userModel);
    Mono<UserModel> findById(UUID id);
    Mono<UserModel> update(UUID id, UserModel userModel);
    Mono<PagingResult<UserModel>> findAll(QueryParams queryParams);
}
