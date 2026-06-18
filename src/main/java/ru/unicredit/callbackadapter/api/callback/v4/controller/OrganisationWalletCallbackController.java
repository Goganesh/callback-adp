package ru.unicredit.callbackadapter.api.callback.v4.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationCertRegistrationResponse;
import ru.unicredit.callbackadapter.api.callback.v4.dto.OrganisationWalletResponse;
import ru.unicredit.callbackadapter.service.CallbackResponseService;

@RestController
@RequestMapping(path = "/api/{version}/organisation/callback/wallet", consumes = MediaType.APPLICATION_JSON_VALUE, version = "v4")
@ResponseStatus(HttpStatus.OK)
@Tag(name = "callback-wallet")
public class OrganisationWalletCallbackController {

    private final CallbackResponseService callbackResponseService;

    public OrganisationWalletCallbackController(CallbackResponseService callbackResponseService) {
        this.callbackResponseService = callbackResponseService;
    }

    @PostMapping("/OrganisationRegistration")
    @Operation(summary = "Callback на регистрацию Клиента-ЮЛ на ПлЦР")
    @ApiResponse(responseCode = "200", description = "Callback принят")
    public void callbackRegistrationOrganisation(
            @RequestHeader(required = false) String referenceId,
            @Valid @RequestBody OrganisationWalletResponse payload) {
        callbackResponseService.saveRegistrationOrganisation(referenceId, payload);
    }

    @PostMapping("/OrganisationCertRegistration")
    @Operation(summary = "Callback на привязку СКПЭП к СЦР Клиента-ЮЛ на ПлЦР (регистрация сертификата Клиента-ЮЛ)")
    @ApiResponse(responseCode = "200", description = "Callback принят")
    public void callbackOrganisationCertRegistration(
            @RequestHeader(required = false) String referenceId,
            @Valid @RequestBody OrganisationCertRegistrationResponse payload) {
        callbackResponseService.saveOrganisationCertRegistration(referenceId, payload);
    }
}
