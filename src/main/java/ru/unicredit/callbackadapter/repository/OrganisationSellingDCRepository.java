package ru.unicredit.callbackadapter.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDC;

public interface OrganisationSellingDCRepository extends JpaRepository<OrganisationSellingDC, UUID> {

    Optional<OrganisationSellingDC> findByCallbackResponseId(UUID callbackResponseId);
}
