package io.mosip.authentication.core.spi.auditLog;

import io.mosip.authentication.core.auditLog.dto.AuditEventRequest;
import io.mosip.authentication.core.auditLog.dto.AuditEventResponse;

import javax.validation.Valid;

public interface AuditLogService {
    AuditEventResponse logAuditEvent(@Valid AuditEventRequest auditEventRequest);
}
