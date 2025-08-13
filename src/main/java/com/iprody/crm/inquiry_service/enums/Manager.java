package com.iprody.crm.inquiry_service.enums;

import java.util.UUID;

public enum Manager {
    HEAD_MANAGER("12345678-1234-1234-1234-123456789000");

    private final String value;

    Manager(String value) {
        this.value = value;
    }

    public UUID getValue() {
        return UUID.fromString(value);
    }
}
