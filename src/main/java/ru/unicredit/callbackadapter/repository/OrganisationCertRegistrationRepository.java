package ru.unicredit.callbackadapter.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.unicredit.callbackadapter.entity.OrganisationCertRegistration;

public interface OrganisationCertRegistrationRepository extends JpaRepository<OrganisationCertRegistration, UUID> {

    Optional<OrganisationCertRegistration> findByCallbackResponseId(UUID callbackResponseId);
}
