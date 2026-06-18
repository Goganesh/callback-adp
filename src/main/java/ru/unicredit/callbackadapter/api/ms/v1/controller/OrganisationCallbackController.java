package ru.unicredit.callbackadapter.api.ms.v1.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.UUID;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.unicredit.callbackadapter.api.ms.v1.dto.CallbackResultDto;
import ru.unicredit.callbackadapter.api.ms.v1.dto.OrganisationCallbackType;
import ru.unicredit.callbackadapter.service.OrganisationCallbackResultService;

@RestController
@RequestMapping(path = "/api/ms/{version}/organisation/callback", produces = MediaType.APPLICATION_JSON_VALUE, version = "v1")
@Tag(name = "ms-callback-api")
public class OrganisationCallbackController {

    private final OrganisationCallbackResultService organisationCallbackResultService;

    public OrganisationCallbackController(OrganisationCallbackResultService organisationCallbackResultService) {
        this.organisationCallbackResultService = organisationCallbackResultService;
    }

    @GetMapping("/{callbackType}")
    public CallbackResultDto<?> getResultByCorrelationId(@PathVariable OrganisationCallbackType callbackType,
                                                         @RequestParam UUID correlationId) {
        return organisationCallbackResultService.getResult(callbackType.toCallbackType(), correlationId);
    }
}
