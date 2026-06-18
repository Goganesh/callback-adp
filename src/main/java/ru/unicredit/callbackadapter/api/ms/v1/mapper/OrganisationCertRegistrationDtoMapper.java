package ru.unicredit.callbackadapter.api.ms.v1.mapper;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.api.ms.v1.dto.OrganisationCertRegistrationDto;
import ru.unicredit.callbackadapter.entity.OrganisationCertRegistration;

@Component
public class OrganisationCertRegistrationDtoMapper {

    public OrganisationCertRegistrationDto toDto(OrganisationCertRegistration organisationCertRegistration) {
        return new OrganisationCertRegistrationDto(
                organisationCertRegistration.getOperationId(),
                organisationCertRegistration.getCorrelationId(),
                organisationCertRegistration.getParticipantId(),
                organisationCertRegistration.getParticipantWalletId(),
                organisationCertRegistration.getOrganisationId(),
                organisationCertRegistration.getAlbumVersion(),
                organisationCertRegistration.getOrganisationStatus(),
                organisationCertRegistration.getWalletStatus(),
                organisationCertRegistration.getAgreementNumber(),
                organisationCertRegistration.getAgreementDate(),
                organisationCertRegistration.getDcAccountNumber(),
                organisationCertRegistration.getAdditionalInfo(),
                organisationCertRegistration.getMessageCreationDateTime(),
                organisationCertRegistration.getAdditionalParameters()
        );
    }
}
