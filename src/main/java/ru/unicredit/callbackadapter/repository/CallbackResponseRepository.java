package ru.unicredit.callbackadapter.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.unicredit.callbackadapter.entity.CallbackResponse;
import ru.unicredit.callbackadapter.entity.CallbackType;

public interface CallbackResponseRepository extends JpaRepository<CallbackResponse, UUID> {

    Optional<CallbackResponse> findByCallbackTypeAndCorrelationId(
            CallbackType callbackType,
            UUID correlationId);
}
