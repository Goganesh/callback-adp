package ru.unicredit.callbackadapter.api.ms.v1.mapper;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.api.ms.v1.dto.OrganisationRegistrationDto;
import ru.unicredit.callbackadapter.entity.OrganisationRegistration;

@Component
public class OrganisationRegistrationDtoMapper {

    public OrganisationRegistrationDto toDto(OrganisationRegistration organisationRegistration) {
        return new OrganisationRegistrationDto(
                organisationRegistration.getOperationId(),
                organisationRegistration.getCorrelationId(),
                organisationRegistration.getParticipantId(),
                organisationRegistration.getParticipantWalletId(),
                organisationRegistration.getOrganisationId(),
                organisationRegistration.getAlbumVersion(),
                organisationRegistration.getOrganisationStatus(),
                organisationRegistration.getWalletStatus(),
                organisationRegistration.getMessageCreationDateTime(),
                organisationRegistration.getAdditionalParameters()
        );
    }
}
