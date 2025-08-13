package com.iprody.crm.inquiry_service.enums;

import java.util.Arrays;

public enum Filter {

    created_at,
    status;

    /**
     * For contains check.
     */
    public static boolean contains(String filterName) {
        return Arrays.stream(values())
                .anyMatch(s -> s.name().equalsIgnoreCase(filterName));
    }
}
