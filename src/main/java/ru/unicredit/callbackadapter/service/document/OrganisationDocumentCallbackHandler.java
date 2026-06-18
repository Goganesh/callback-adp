package ru.unicredit.callbackadapter.service.document;

import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.CallbackType;

public interface OrganisationDocumentCallbackHandler {

    CallbackType callbackType();

    void handle(byte[] xml, CallbackResponse callbackResponse);
}
