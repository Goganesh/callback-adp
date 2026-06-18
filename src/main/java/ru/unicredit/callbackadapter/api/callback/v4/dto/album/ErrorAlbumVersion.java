package ru.unicredit.callbackadapter.api.callback.v4.dto.album;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ErrorAlbumVersion {
    ALBUM_2022_2("2022.2"),
    ALBUM_2024_03("2024.03"),
    ALBUM_2025_01("2025.01"),
    ALBUM_2025_07("2025.07"),
    ALBUM_2026_01("2026.01"),
    ALBUM_2026_07("2026.07");

    private final String value;

    ErrorAlbumVersion(String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    @JsonCreator
    public static ErrorAlbumVersion fromValue(String value) {
        for (ErrorAlbumVersion item : values()) {
            if (item.value.equals(value)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Unknown value: " + value);
    }
}
