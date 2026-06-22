package com.example.taskManager.query;

import com.example.taskManager.dto.TaskFilterDTO;
import com.example.taskManager.entity.Tag;
import lombok.experimental.UtilityClass;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.List;

@UtilityClass
public final class TaskQueryBuilder {

    public Query build(TaskFilterDTO filter, List<Tag> tags) {

        Query query = new Query();

        if (filter.projectId() != null)
            query.addCriteria(Criteria.where("projectId").is(filter.projectId()));

        if (filter.status() != null)
            query.addCriteria(Criteria.where("status").is(filter.status()));

        if (filter.title() != null && !filter.title().isBlank())
            query.addCriteria(Criteria.where("title").regex(filter.title(), "i"));

        if (filter.priority() != null)
            query.addCriteria(Criteria.where("priority").is(filter.priority()));

        if (filter.dueDateFrom() != null || filter.dueDateTo() != null) {

            Criteria criteria = Criteria.where("dueDate");

            if (filter.dueDateFrom() != null)
                criteria.gte(filter.dueDateFrom());

            if (filter.dueDateTo() != null)
                criteria.lte(filter.dueDateTo());

            query.addCriteria(criteria);
        }

        if (tags != null && !tags.isEmpty())
            query.addCriteria(Criteria.where("tags").all(tags));

        return query;
    }

    public Sort buildSort(
            String sortBy,
            String direction
    ) {

        return Sort.by(
                Sort.Direction.fromString(direction),
                sortBy
        );
    }
}
