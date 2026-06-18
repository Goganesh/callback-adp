package ru.unicredit.callbackadapter.service.document.handler;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.CallbackType;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDC;
import ru.unicredit.callbackadapter.service.OrganisationSellingDCService;
import ru.unicredit.callbackadapter.service.document.OrganisationDocumentCallbackHandler;
import ru.unicredit.callbackadapter.service.document.mapper.OrganisationSellingDCXmlMapper;

@Component
public class OrganisationSellingDCCallbackHandler implements OrganisationDocumentCallbackHandler {

    private final OrganisationSellingDCXmlMapper mapper;
    private final OrganisationSellingDCService service;

    public OrganisationSellingDCCallbackHandler(
            OrganisationSellingDCXmlMapper mapper,
            OrganisationSellingDCService service) {
        this.mapper = mapper;
        this.service = service;
    }

    @Override
    public CallbackType callbackType() {
        return CallbackType.OrganisationSellingDC;
    }

    @Override
    public void handle(byte[] xml, CallbackResponse callbackResponse) {
        OrganisationSellingDC organisationSellingDC = mapper.toEntity(xml, callbackResponse);
        service.create(organisationSellingDC);
    }
}
