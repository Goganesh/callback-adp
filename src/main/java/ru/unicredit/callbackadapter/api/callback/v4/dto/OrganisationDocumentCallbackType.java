package ru.unicredit.callbackadapter.api.callback.v4.dto;

import ru.unicredit.callbackadapter.entity.CallbackType;

public enum OrganisationDocumentCallbackType {
    OrganisationBuyingDC,
    OrganisationSellingDC,
    OrganisationSellingDCPossibilityResponse;

    public CallbackType toCallbackType() {
        return CallbackType.valueOf(name());
    }
}
