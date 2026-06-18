package ru.unicredit.callbackadapter.api.callback.v4.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationDocumentCallbackType;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationDocumentResponse;
import ru.unicredit.callbackadapter.service.document.OrganisationDocumentCallbackService;

@RestController
@RequestMapping(path = "/api/{version}/organisation/callback", consumes = MediaType.APPLICATION_JSON_VALUE, version = "v4")
@ResponseStatus(HttpStatus.OK)
@Tag(name = "callback")
public class OrganisationDocumentCallbackController {

    private final OrganisationDocumentCallbackService organisationDocumentCallbackService;

    public OrganisationDocumentCallbackController(OrganisationDocumentCallbackService organisationDocumentCallbackService) {
        this.organisationDocumentCallbackService = organisationDocumentCallbackService;
    }

    @PostMapping("/{callbackType}")
    @Operation(summary = "Callback на получение документов (КА-конвертов) Клиента-ЮЛ ПлЦР")
    @ApiResponse(responseCode = "200", description = "Callback принят")
    public void callbackOrganisationOperation(
            @PathVariable OrganisationDocumentCallbackType callbackType,
            @RequestHeader(required = false) String referenceId,
            @Valid @RequestBody OrganisationDocumentResponse payload) {
        organisationDocumentCallbackService.saveOrganisationDocument(
                callbackType.toCallbackType(),
                referenceId,
                payload);
    }
}
