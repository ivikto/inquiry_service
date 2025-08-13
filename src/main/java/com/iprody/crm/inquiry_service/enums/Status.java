package com.iprody.crm.inquiry_service.enums;

import java.util.Arrays;

public enum Status {
    NEW, IN_PROGRESS, PAYMENT, PAID, REJECTED;


    /**
     * For contains check.
     */
    public static boolean contains(String statusName) {
        return Arrays.stream(values())
                .anyMatch(s -> s.name().equalsIgnoreCase(statusName));
    }
}
