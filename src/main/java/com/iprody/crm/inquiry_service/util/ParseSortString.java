package com.iprody.crm.inquiry_service.util;

import com.iprody.crm.inquiry_service.enums.Filter;
import org.springframework.data.domain.Sort;

/**
 * Parse sort string for inquiry search endpoint.
 */
public class ParseSortString {

    /**
     * Parse sort string.
     */
    public static Sort parseSort(String sort) {
        String[] parts = sort.split(",");
        String property = parts[0];
        if (!Filter.contains(property)) {
            property = "created_at";
        }
        Sort.Direction direction = parts.length > 1 && parts[1].equalsIgnoreCase("asc")
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;
        return Sort.by(direction, property);
    }
}
