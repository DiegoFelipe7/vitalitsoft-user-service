package com.vitalitsoft.infrastructure.driven.adapters.r2dbc.shared;


import com.vitalitsoft.domain.shared.pagination.QueryParams;
import com.vitalitsoft.infrastructure.driven.adapters.r2dbc.helper.BaseR2DBCCriteria;

public class BaseCriteria extends BaseR2DBCCriteria {
    public BaseCriteria(QueryParams queryParams) {
        super(queryParams);
        this.addFilters();
        this.applyGlobalFilters();
    }

    @Override
    public void addFilters() {
        // Implement any specific filters for the base criteria if needed
        // For now, it just initializes the criteria without additional filters
    }


}
