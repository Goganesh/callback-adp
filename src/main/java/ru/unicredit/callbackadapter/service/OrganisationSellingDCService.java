package ru.unicredit.callbackadapter.service;

import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDC;
import ru.unicredit.callbackadapter.repository.OrganisationSellingDCRepository;

@Service
public class OrganisationSellingDCService {

    private final OrganisationSellingDCRepository organisationSellingDCRepository;

    public OrganisationSellingDCService(OrganisationSellingDCRepository organisationSellingDCRepository) {
        this.organisationSellingDCRepository = organisationSellingDCRepository;
    }

    @Transactional(readOnly = true)
    public Optional<OrganisationSellingDC> findByCallbackResponseId(UUID callbackResponseId) {
        return organisationSellingDCRepository.findByCallbackResponseId(callbackResponseId);
    }

    @Transactional
    public OrganisationSellingDC create(OrganisationSellingDC organisationSellingDC) {
        return organisationSellingDCRepository.save(organisationSellingDC);
    }
}
