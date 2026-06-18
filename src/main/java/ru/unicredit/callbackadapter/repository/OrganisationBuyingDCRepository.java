package ru.unicredit.callbackadapter.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.unicredit.callbackadapter.entity.OrganisationBuyingDC;

public interface OrganisationBuyingDCRepository extends JpaRepository<OrganisationBuyingDC, UUID> {

    Optional<OrganisationBuyingDC> findByCallbackResponseId(UUID callbackResponseId);
}
