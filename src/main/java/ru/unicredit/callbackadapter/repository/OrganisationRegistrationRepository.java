package ru.unicredit.callbackadapter.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.unicredit.callbackadapter.entity.OrganisationRegistration;

public interface OrganisationRegistrationRepository extends JpaRepository<OrganisationRegistration, UUID> {

    Optional<OrganisationRegistration> findByCallbackResponseId(UUID callbackResponseId);
}
