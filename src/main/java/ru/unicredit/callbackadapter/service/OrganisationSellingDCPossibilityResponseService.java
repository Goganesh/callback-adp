package ru.unicredit.callbackadapter.service;

import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import ru.unicredit.callbackadapter.entity.OrganisationSellingDCPossibilityResponse;
import ru.unicredit.callbackadapter.repository.OrganisationSellingDCPossibilityResponseRepository;

@Service
public class OrganisationSellingDCPossibilityResponseService {

    private final OrganisationSellingDCPossibilityResponseRepository repository;

    public OrganisationSellingDCPossibilityResponseService(
            OrganisationSellingDCPossibilityResponseRepository repository) {
        this.repository = repository;
    }

    public Optional<OrganisationSellingDCPossibilityResponse> findByCallbackResponseId(UUID callbackResponseId) {
        return repository.findByCallbackResponseId(callbackResponseId);
    }

    public OrganisationSellingDCPossibilityResponse create(
            OrganisationSellingDCPossibilityResponse possibilityResponse) {
        return repository.save(possibilityResponse);
    }
}
