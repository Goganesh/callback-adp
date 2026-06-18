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
import ru.unicredit.callbackadapter.api.callback.v4.dto.CallbackErrorResponse;
import ru.unicredit.callbackadapter.service.CallbackResponseService;

@RestController
@RequestMapping(path = "/api/{version}/organisation/callback/error", consumes = MediaType.APPLICATION_JSON_VALUE, version = "v4")
@ResponseStatus(HttpStatus.OK)
@Tag(name = "callback-error")
public class OrganizationCallbackErrorController {

    private final CallbackResponseService callbackResponseService;

    public OrganizationCallbackErrorController(CallbackResponseService callbackResponseService) {
        this.callbackResponseService = callbackResponseService;
    }

    @PostMapping
    @Operation(summary = "Callback на ошибки в процессах Клиента-ЮЛ")
    @ApiResponse(responseCode = "200", description = "Callback принят")
    public void callbackOrganisationError(
            @RequestHeader(required = false) String referenceId,
            @Valid @RequestBody CallbackErrorResponse payload) {
        callbackResponseService.saveCallbackError(referenceId, payload);
    }
}
