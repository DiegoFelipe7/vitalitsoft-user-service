package com.vitalitsoft.domain.shared.pagination;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import javax.swing.*;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class QueryParams {
    @Builder.Default
    private Integer page = 0;
    @Builder.Default
    private Integer size = 10;
    @Builder.Default
    private String sortField = "";
    @Builder.Default
    private String searchKey = "";
    @Builder.Default
    private SortOrder sortOrder = SortOrder.ASCENDING;

}
