package com.vitalitsoft.infrastructure.driven.adapters.r2dbc.shared;


import com.vitalitsoft.domain.shared.pagination.PagingResult;
import com.vitalitsoft.domain.shared.pagination.QueryParams;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.function.Function;

public final class PagingExecutor {
    private PagingExecutor() {
        throw new IllegalStateException("Utility class");
    }


    public static <E, M> Mono<PagingResult<M>> execute(
            QueryParams queryParams,
            Mono<List<E>> monoList,
            Mono<Long> countMono,
            Function<E, M> mapper
    ) {
        return Mono.zip(monoList, countMono)
                .map(tuple -> new PagingResult<>(
                        tuple.getT1().stream().map(mapper).toList(),
                        queryParams.getPage(),
                        queryParams.getSize(),
                        tuple.getT2(),
                        (int) Math.ceil((double) tuple.getT2() / queryParams.getSize())));


    }

}