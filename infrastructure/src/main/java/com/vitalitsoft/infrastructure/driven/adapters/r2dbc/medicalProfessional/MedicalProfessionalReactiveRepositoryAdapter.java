package com.vitalitsoft.infrastructure.driven.adapters.r2dbc.medicalProfessional;


import com.vitalitsoft.domain.medicalProfessional.MedicalProfessionalModel;
import com.vitalitsoft.domain.medicalProfessional.gateways.MedicalProfessionalRepository;
import com.vitalitsoft.domain.shared.constants.HttpStatus;
import com.vitalitsoft.domain.shared.exception.NexusException;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.helper.ReactiveAdapterOperations;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.medicalProfessional.mapper.MedicalProfessionalMapper;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.shared.BaseCriteria;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.shared.PagingExecutor;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.user.UserReactiveRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
public class MedicalProfessionalReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        MedicalProfessionalModel,
        MedicalProfessional,
        UUID,
        MedicalProfessionalReactiveRepository
        > implements MedicalProfessionalRepository {
    private final R2dbcEntityTemplate template;
    private final UserReactiveRepository userRepository;

    public MedicalProfessionalReactiveRepositoryAdapter(MedicalProfessionalReactiveRepository repository, ObjectMapper mapper, R2dbcEntityTemplate template, UserReactiveRepository userRepository) {
        super(repository, mapper, d -> mapper.mapBuilder(d, MedicalProfessionalModel.MedicalProfessionalModelBuilder.class).build());
        this.template = template;
        this.userRepository = userRepository;
    }

    @Override
    public Mono<PagingResult<MedicalProfessionalModel>> findAll(QueryParams queryParams) {
        BaseCriteria criteria = new BaseCriteria(queryParams);
        return PagingExecutor.execute(
                queryParams,
                template.select(criteria.buildQuery(queryParams), MedicalProfessional.class)
                        .flatMap(this::loadUserRelation)
                        .collectList(),
                repository.count(),
                model -> model
        );
    }

    @Override
    public Mono<MedicalProfessionalModel> save(MedicalProfessionalModel entity) {
        return this.repository.save(MedicalProfessionalMapper.mapToEntity(entity))
                .flatMap(this::loadUserRelation);
    }

    @Override
    public Mono<MedicalProfessionalModel> update(UUID id, MedicalProfessionalModel professionalProfileModel) {
        MedicalProfessional medicalProfessional = MedicalProfessionalMapper.mapToEntity(professionalProfileModel);
        return template.update(medicalProfessional)
                .switchIfEmpty(Mono.error(
                        new NexusException(
                                NexusException.Type.MEDICAL_PROFESSIONAL_NOT_FOUND,
                                HttpStatus.NOT_FOUND
                        )
                ))
                .map(MedicalProfessionalMapper::mapToModel);
    }

    @Override
    public Mono<MedicalProfessionalModel> findById(UUID id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new NexusException(NexusException.Type.PROFESSIONAL_PROFILE_NOT_FOUND, HttpStatus.NOT_FOUND)))
                .flatMap(this::loadUserRelation);
    }


    @Override
    public Mono<MedicalProfessionalModel> findByMedicalLicense(String licenseNumber) {
        return this.repository.findByMedicalLicense(licenseNumber)
                .map(MedicalProfessionalMapper::mapToModel);
    }

    private Mono<MedicalProfessionalModel> loadUserRelation(MedicalProfessional entity) {
        return userRepository.findById(entity.getUserId())
                .map(user -> MedicalProfessionalMapper.mapToModelWithUser(entity, user));
    }

}
