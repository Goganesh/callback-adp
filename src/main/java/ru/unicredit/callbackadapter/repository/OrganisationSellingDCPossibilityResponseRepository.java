package ru.unicredit.callbackadapter.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDCPossibilityResponse;

public interface OrganisationSellingDCPossibilityResponseRepository
        extends JpaRepository<OrganisationSellingDCPossibilityResponse, UUID> {

    Optional<OrganisationSellingDCPossibilityResponse> findByCallbackResponseId(UUID callbackResponseId);
}
