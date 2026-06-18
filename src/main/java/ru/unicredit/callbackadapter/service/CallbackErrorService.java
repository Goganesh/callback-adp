package ru.unicredit.callbackadapter.service;

import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.unicredit.callbackadapter.entity.CallbackError;
import ru.unicredit.callbackadapter.repository.CallbackErrorRepository;

@Service
public class CallbackErrorService {

    private final CallbackErrorRepository callbackErrorRepository;

    public CallbackErrorService(CallbackErrorRepository callbackErrorRepository) {
        this.callbackErrorRepository = callbackErrorRepository;
    }

    @Transactional(readOnly = true)
    public Optional<CallbackError> findByCallbackResponseId(UUID callbackResponseId) {
        return callbackErrorRepository.findByCallbackResponseId(callbackResponseId);
    }

    @Transactional
    public CallbackError create(CallbackError callbackError) {
        return callbackErrorRepository.save(callbackError);
    }
}
