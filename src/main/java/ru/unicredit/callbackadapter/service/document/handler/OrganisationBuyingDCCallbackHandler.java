package ru.unicredit.callbackadapter.service.document.handler;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.CallbackType;
import ru.unicredit.callbackadapter.entity.OrganisationBuyingDC;
import ru.unicredit.callbackadapter.service.OrganisationBuyingDCService;
import ru.unicredit.callbackadapter.service.document.OrganisationDocumentCallbackHandler;
import ru.unicredit.callbackadapter.service.document.mapper.OrganisationBuyingDCXmlMapper;

@Component
public class OrganisationBuyingDCCallbackHandler implements OrganisationDocumentCallbackHandler {

    private final OrganisationBuyingDCXmlMapper mapper;
    private final OrganisationBuyingDCService service;

    public OrganisationBuyingDCCallbackHandler(
            OrganisationBuyingDCXmlMapper mapper,
            OrganisationBuyingDCService service) {
        this.mapper = mapper;
        this.service = service;
    }

    @Override
    public CallbackType callbackType() {
        return CallbackType.OrganisationBuyingDC;
    }

    @Override
    public void handle(byte[] xml, CallbackResponse callbackResponse) {
        OrganisationBuyingDC organisationBuyingDC = mapper.toEntity(xml, callbackResponse);
        service.create(organisationBuyingDC);
    }
}
