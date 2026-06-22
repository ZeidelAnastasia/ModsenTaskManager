package com.example.taskManager.query;

import com.example.taskManager.entity.enums.ProjectStatus;
import lombok.experimental.UtilityClass;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

@UtilityClass
public class ProjectQueryBuilder {

    public Query buildProjectFilterQuery(
            String name,
            ProjectStatus status
    ) {

        Query query = new Query();

        if (name != null && !name.isBlank()) {
            query.addCriteria(Criteria.where("name").regex(name, "i"));
        }

        if (status != null) {
            query.addCriteria(Criteria.where("status").is(status));
        }

        return query;
    }

    public Query buildProjectQueryWithSort(
            String name,
            ProjectStatus status,
            String sortBy,
            String direction
    ) {
        Query query = buildProjectFilterQuery(name, status);

        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);

        query.with(sort);

        return query;
    }

    public Query buildProjectQueryWithPagination(
            String name,
            ProjectStatus status,
            String sortBy,
            String direction,
            int page,
            int size
    ) {
        Query query = buildProjectQueryWithSort(name, status, sortBy, direction);

        query.with(PageRequest.of(page, size));

        return query;
    }
}
