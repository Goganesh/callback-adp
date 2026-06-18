package ru.unicredit.callbackadapter.api.ms.v1.mapper;

import org.springframework.stereotype.Component;
import ru.unicredit.callbackadapter.api.ms.v1.dto.OrganisationSellingDCPossibilityResponseDto;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDCPossibilityResponse;

@Component
public class OrganisationSellingDCPossibilityResponseDtoMapper {

    public OrganisationSellingDCPossibilityResponseDto toDto(
            OrganisationSellingDCPossibilityResponse possibilityResponse) {
        return new OrganisationSellingDCPossibilityResponseDto(
                possibilityResponse.getMessageId(),
                possibilityResponse.getMessageCreationDateTime(),
                possibilityResponse.getFromParticipantId(),
                possibilityResponse.getToParticipantId(),
                possibilityResponse.getOperationId(),
                possibilityResponse.getModel(),
                possibilityResponse.getRelatedMessageId(),
                possibilityResponse.getRelatedMessageCreationDateTime(),
                possibilityResponse.getRelatedFromParticipantId(),
                possibilityResponse.getRelatedToParticipantId(),
                possibilityResponse.getRelatedOperationId()
        );
    }
}
