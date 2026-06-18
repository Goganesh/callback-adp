package ru.unicredit.callbackadapter.service.document.handler;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.CallbackType;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDCPossibilityResponse;
import ru.unicredit.callbackadapter.service.OrganisationSellingDCPossibilityResponseService;
import ru.unicredit.callbackadapter.service.document.OrganisationDocumentCallbackHandler;
import ru.unicredit.callbackadapter.service.document.mapper.OrganisationSellingDCPossibilityResponseXmlMapper;

@Component
public class OrganisationSellingDCPossibilityResponseCallbackHandler implements OrganisationDocumentCallbackHandler {

    private final OrganisationSellingDCPossibilityResponseXmlMapper mapper;
    private final OrganisationSellingDCPossibilityResponseService service;

    public OrganisationSellingDCPossibilityResponseCallbackHandler(
            OrganisationSellingDCPossibilityResponseXmlMapper mapper,
            OrganisationSellingDCPossibilityResponseService service) {
        this.mapper = mapper;
        this.service = service;
    }

    @Override
    public CallbackType callbackType() {
        return CallbackType.OrganisationSellingDCPossibilityResponse;
    }

    @Override
    public void handle(byte[] xml, CallbackResponse callbackResponse) {
        OrganisationSellingDCPossibilityResponse possibilityResponse = mapper.toEntity(xml, callbackResponse);
        service.create(possibilityResponse);
    }
}
