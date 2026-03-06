package com.vitalitsoft.infrastructure.driven.adapters.r2dbc.helper;


import com.vitalitsoft.domain.shared.pagination.QueryParams;
import org.springframework.data.domain.Sort;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;

import javax.swing.*;


public abstract class BaseR2DBCCriteria {
    protected Criteria criteria;
    private final QueryParams queryParams;

    protected abstract void addFilters();

    protected BaseR2DBCCriteria(QueryParams queryParams) {
        this.criteria = Criteria.empty();
        this.queryParams = queryParams;
    }

    public Query buildQuery(QueryParams params) {
        this.applyGlobalFilters();
        this.addFilters();

        return Query.query(criteria)
                .sort(buildSort())
                .limit(params.getSize())
                .offset((long) params.getPage() * params.getSize());
    }

    protected Sort buildSort() {
        return Sort.by(
                queryParams.getSortOrder() == SortOrder.ASCENDING
                        ? Sort.Direction.ASC
                        : Sort.Direction.DESC,

                !queryParams.getSortField().isEmpty()
                        ? queryParams.getSortField()
                        : "created_at"
        );
    }

    public void applyGlobalFilters() {
        criteria = queryParams.getSearchKey().isBlank()
                ? Criteria.empty()
                : Criteria.where("search_key")
                .like(queryParams.getSearchKey().trim() + "%");

    }

}
