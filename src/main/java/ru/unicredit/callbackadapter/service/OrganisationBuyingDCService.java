package ru.unicredit.callbackadapter.service;

import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.unicredit.callbackadapter.entity.OrganisationBuyingDC;
import ru.unicredit.callbackadapter.repository.OrganisationBuyingDCRepository;

@Service
public class OrganisationBuyingDCService {

    private final OrganisationBuyingDCRepository organisationBuyingDCRepository;

    public OrganisationBuyingDCService(OrganisationBuyingDCRepository organisationBuyingDCRepository) {
        this.organisationBuyingDCRepository = organisationBuyingDCRepository;
    }

    @Transactional(readOnly = true)
    public Optional<OrganisationBuyingDC> findByCallbackResponseId(UUID callbackResponseId) {
        return organisationBuyingDCRepository.findByCallbackResponseId(callbackResponseId);
    }

    @Transactional
    public OrganisationBuyingDC create(OrganisationBuyingDC organisationBuyingDC) {
        return organisationBuyingDCRepository.save(organisationBuyingDC);
    }
}
