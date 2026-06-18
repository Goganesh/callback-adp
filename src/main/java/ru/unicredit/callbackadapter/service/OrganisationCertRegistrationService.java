package ru.unicredit.callbackadapter.service;

import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.unicredit.callbackadapter.entity.OrganisationCertRegistration;
import ru.unicredit.callbackadapter.repository.OrganisationCertRegistrationRepository;

@Service
public class OrganisationCertRegistrationService {

    private final OrganisationCertRegistrationRepository organisationCertRegistrationRepository;

    public OrganisationCertRegistrationService(
            OrganisationCertRegistrationRepository organisationCertRegistrationRepository) {
        this.organisationCertRegistrationRepository = organisationCertRegistrationRepository;
    }

    @Transactional(readOnly = true)
    public Optional<OrganisationCertRegistration> findByCallbackResponseId(UUID callbackResponseId) {
        return organisationCertRegistrationRepository.findByCallbackResponseId(callbackResponseId);
    }

    @Transactional
    public OrganisationCertRegistration create(OrganisationCertRegistration organisationCertRegistration) {
        return organisationCertRegistrationRepository.save(organisationCertRegistration);
    }
}
