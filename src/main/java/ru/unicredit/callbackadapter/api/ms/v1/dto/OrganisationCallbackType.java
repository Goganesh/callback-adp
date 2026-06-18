package ru.unicredit.callbackadapter.api.ms.v1.dto;

import ru.unicredit.callbackadapter.entity.CallbackType;

public enum OrganisationCallbackType {
    OrganisationRegistration,
    OrganisationCertRegistration,
    OrganisationBuyingDC,
    OrganisationSellingDC,
    OrganisationSellingDCPossibilityResponse;

    public CallbackType toCallbackType() {
        return CallbackType.valueOf(name());
    }
}
