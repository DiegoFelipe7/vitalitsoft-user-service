package com.vitalitsoft.domain.shared.pagination;


import lombok.Builder;
import lombok.With;

import java.util.List;

@With
@Builder(toBuilder = true)
public record PagingResult<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages
){
    public <R> PagingResult<R> withNewContent(List<R> newContent) {
        return PagingResult.<R>builder()
                .content(newContent)
                .page(this.page)
                .size(this.size)
                .totalElements(this.totalElements)
                .totalPages(this.totalPages)
                .build();
    }

}

