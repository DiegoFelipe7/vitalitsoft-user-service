package com.vitalitsoft.infrastructure.driven.adapters.mongo.patient;

import com.vitalitsoft.domain.patient.gateways.PatientRepository;
import com.vitalitsoft.domain.patient.model.PatientModel;
import com.vitalitsoft.domain.shared.constants.HttpStatus;
import com.vitalitsoft.domain.shared.exception.NexusException;
import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;
import com.vitalitsoft.infrastructure.driven.adapters.mongo.helper.AdapterOperations;
import com.vitalitsoft.infrastructure.driven.adapters.mongo.patient.mapper.PatientMapper;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.List;

@Repository
public class PatientRepositoryAdapter extends AdapterOperations<PatientModel, Patient, String, PatientDBRepository> implements PatientRepository {

    public PatientRepositoryAdapter(PatientDBRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.mapBuilder(d, PatientModel.PatientModelBuilder.class).build());
    }


    @Override
    public Mono<PatientModel> save(PatientModel patient) {
        return repository.save(PatientMapper.mapToEntity(patient))
                .map(PatientMapper::mapToModel);
    }

    @Override
    public Mono<PagingResult<PatientModel>> findAll(QueryParams queryParams) {
       /* Pageable pageable = PageRequest.of(queryParams.getPage(), queryParams.getSize());
        return repository.findAll()
                .collectList()
                .zipWith(repository.count())
                .map(tuple -> new PagingResult<>(
                        tuple.getT1().stream().map(PatientMapper::mapToModel).toList(),
                        queryParams.getPage(),
                        queryParams.getSize(),
                        tuple.getT2(),
                        (int) Math.ceil((double) tuple.getT2() / queryParams.getSize())
                ));*/
        return Mono.empty();
    }

    @Override
    public Mono<List<PatientModel>> findAllByDocumentNumber(String documentNumber) {
        return repository.findByPersonalInfoDocumentNumberStartingWithIgnoreCase(documentNumber)
                .map(PatientMapper::mapToModel)
                .collectList();
    }

    @Override
    public Mono<PatientModel> findByDocumentNumber(String documentNumber) {
        return repository.findByPersonalInfoDocumentNumber(documentNumber)
                .switchIfEmpty(Mono.error(new NexusException(NexusException.Type.PATIENT_NOT_FOUND, HttpStatus.NOT_FOUND)))
                .map(PatientMapper::mapToModel);
    }
}
