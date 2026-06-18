package ru.unicredit.callbackadapter.api.callback.v4.dto.album;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum OrganizationCertRegistrationAlbumVersion {
    ALBUM_2024_03("2024.03");

    private final String value;

    OrganizationCertRegistrationAlbumVersion(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static OrganizationCertRegistrationAlbumVersion fromValue(String value) {
        for (OrganizationCertRegistrationAlbumVersion item : values()) {
            if (item.value.equals(value)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Unknown value: " + value);
    }
}
