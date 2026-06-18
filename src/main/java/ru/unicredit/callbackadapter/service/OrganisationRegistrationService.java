package ru.unicredit.callbackadapter.service;

import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.unicredit.callbackadapter.entity.OrganisationRegistration;
import ru.unicredit.callbackadapter.repository.OrganisationRegistrationRepository;

@Service
public class OrganisationRegistrationService {

    private final OrganisationRegistrationRepository organisationRegistrationRepository;

    public OrganisationRegistrationService(OrganisationRegistrationRepository organisationRegistrationRepository) {
        this.organisationRegistrationRepository = organisationRegistrationRepository;
    }

    @Transactional(readOnly = true)
    public Optional<OrganisationRegistration> findByCallbackResponseId(UUID callbackResponseId) {
        return organisationRegistrationRepository.findByCallbackResponseId(callbackResponseId);
    }

    @Transactional
    public OrganisationRegistration create(OrganisationRegistration organisationRegistration) {
        return organisationRegistrationRepository.save(organisationRegistration);
    }
}
