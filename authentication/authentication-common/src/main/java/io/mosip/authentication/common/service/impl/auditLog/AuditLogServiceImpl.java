package io.mosip.authentication.common.service.impl.auditLog;

import java.time.LocalDateTime;
import java.util.UUID;

import io.mosip.authentication.common.service.entity.AuditEventEntity;
import io.mosip.authentication.common.service.repository.AuditEventRepository;
import io.mosip.authentication.core.auditLog.dto.AuditEventRequest;
import io.mosip.authentication.core.auditLog.dto.AuditEventResponse;
import io.mosip.authentication.core.spi.auditLog.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



/**
 * Audit Log Service Implementation
 *
 * @author Okey
 */
@Service
public class AuditLogServiceImpl implements AuditLogService {

    @Autowired
    private AuditEventRepository auditEventRepository;

    /**
     * Log audit event to database
     *
     * @param auditEventRequest audit event details
     * @return AuditEventResponse
     */
    public AuditEventResponse logAuditEvent(AuditEventRequest auditEventRequest) {
        String eventId = generateEventId();

        AuditEventEntity entity = new AuditEventEntity();
        entity.setEventId(eventId);
        entity.setEventType(auditEventRequest.getEventType());
        entity.setDescription(auditEventRequest.getDescription());
        entity.setUserId(auditEventRequest.getUserId());
        entity.setTimestamp(LocalDateTime.now());
        entity.setCreatedAt(LocalDateTime.now());

        auditEventRepository.save(entity);

        AuditEventResponse response = new AuditEventResponse();
        response.setEventId(eventId);

        return response;
    }

    /**
     * Generate unique event ID
     *
     * @return generated event ID
     */
    private String generateEventId() {
        return "AUDIT_" + UUID.randomUUID().toString() + "_" + System.currentTimeMillis();
    }
}