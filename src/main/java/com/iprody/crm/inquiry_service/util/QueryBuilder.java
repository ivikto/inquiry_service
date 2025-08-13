package com.iprody.crm.inquiry_service.util;

import org.springframework.data.domain.Pageable;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;

import java.util.UUID;

public class QueryBuilder {
    private final Pageable pageable;
    private final UUID customerRefId;
    private final UUID managerRefId;
    private final UUID productRefId;
    private final String status;

    private QueryBuilder(Pageable pageable, UUID customerRefId, UUID managerRefId, UUID productRefId, String status) {
        this.pageable = pageable;
        this.customerRefId = customerRefId;
        this.managerRefId = managerRefId;
        this.productRefId = productRefId;
        this.status = status;
    }

    public static Query build(Pageable pageable, UUID customerRefId, UUID managerRefId, UUID productRefId, String status) {
        return new QueryBuilder(pageable, customerRefId, managerRefId,productRefId, status).getQuery();
    }


    public Query getQuery() {
        return Query.query(this.getCriteria()).with(pageable);

    }

    private Criteria getCriteria() {
        Criteria criteria = Criteria.empty();

        if (customerRefId != null) {
            criteria = criteria.and("customerRefId").is(customerRefId);
        }
        if (managerRefId != null) {
            criteria = criteria.and("managerRefId").is(managerRefId);
        }
        if (productRefId != null) {
            criteria = criteria.and("productRefId").is(productRefId);
        }
        if (status != null) {
            criteria = criteria.and("status").is(status);
        }

        return criteria;
    }
}
