package com.vitalitsoft.infrastructure.driven.adapters.r2dbc.user;



import com.vitalitsoft.domain.shared.constants.HttpStatus;
import com.vitalitsoft.domain.shared.exception.NexusException;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;
import com.vitalitsoft.domain.user.UserModel;
import com.vitalitsoft.domain.user.gateways.UserRepository;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.helper.ReactiveAdapterOperations;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.shared.BaseCriteria;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.shared.PagingExecutor;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.user.mapper.UserMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class UserReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        UserModel,
        User,
        UUID,
        UserReactiveRepository
        > implements UserRepository {
    private final R2dbcEntityTemplate template;

    public UserReactiveRepositoryAdapter(UserReactiveRepository repository, ObjectMapper mapper, R2dbcEntityTemplate template) {
        super(repository, mapper, d -> mapper.mapBuilder(d, UserModel.UserModelBuilder.class).build());
        this.template = template;
    }

    @Override
    public Mono<UserModel> save(UserModel userModel) {
        return this.repository.save(UserMapper.mapToEntity(userModel))
                .map(UserMapper::mapToModel);
    }

    @Override
    public Mono<UserModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException("USUARIO NO ENCONTRADO", HttpStatus.NOT_FOUND)))
                .map(UserMapper::mapToModel);
    }

    @Override
    public Mono<UserModel> update(UUID id, UserModel userModel) {
        return null;
    }


    @Override
    public Mono<PagingResult<UserModel>> findAll(QueryParams queryParams) {
        BaseCriteria criteria = new BaseCriteria(queryParams);
        return PagingExecutor.execute(
                queryParams,
                this.template.select(criteria.buildQuery(queryParams), User.class).collectList(),
                this.repository.count(),
                UserMapper::mapToModel
        );
    }
}
