package ru.unicredit.callbackadapter.api.callback.v4.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum WalletStatus {
	ACTIVE("Active"),
	BLOCKED("Blocked"),
	CLOSED("Closed"),
	PROCESSED("Processed");

	private final String value;

	WalletStatus(String value) {
		this.value = value;
	}

	@JsonValue
	public String value() {
		return value;
	}

	@JsonCreator
	public static WalletStatus fromValue(String value) {
		for (WalletStatus item : values()) {
			if (item.value.equals(value)) {
				return item;
			}
		}
		throw new IllegalArgumentException("Unknown value: " + value);
	}
}
