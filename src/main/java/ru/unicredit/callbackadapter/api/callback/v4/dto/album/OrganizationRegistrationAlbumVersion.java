package ru.unicredit.callbackadapter.api.callback.v4.dto.album;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum OrganizationRegistrationAlbumVersion {
    ALBUM_2025_01("2025.01");

    private final String value;

    OrganizationRegistrationAlbumVersion(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static OrganizationRegistrationAlbumVersion fromValue(String value) {
        for (OrganizationRegistrationAlbumVersion item : values()) {
            if (item.value.equals(value)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Unknown value: " + value);
    }
}
