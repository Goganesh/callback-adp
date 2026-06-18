package ru.unicredit.callbackadapter.repository;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.unicredit.callbackadapter.entity.CallbackError;

public interface CallbackErrorRepository extends JpaRepository<CallbackError, UUID> {

    Optional<CallbackError> findByCallbackResponseId(UUID callbackResponseId);
}
