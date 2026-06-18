package ru.unicredit.callbackadapter.api.callback.v4.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum OrganisationStatus {
    REGISTERED("Registered"),
    PROCESSED("Processed");

    private final String value;

    OrganisationStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static OrganisationStatus fromValue(String value) {
        for (OrganisationStatus item : values()) {
            if (item.value.equals(value)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Unknown value: " + value);
    }
}
