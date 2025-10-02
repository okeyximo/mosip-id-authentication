package io.mosip.authentication.service.controller;

import javax.validation.Valid;

import io.mosip.authentication.core.auditLog.dto.AuditEventRequest;
import io.mosip.authentication.core.auditLog.dto.AuditEventResponse;
import io.mosip.authentication.core.spi.auditLog.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Audit Log Controller for event logging
 *
 * @author Okey
 */
@RestController
@RequestMapping("/api/v1")
@Tag(name = "audit-log", description = "Audit Logging API")
public class AuditLogController {

    @Autowired
    private AuditLogService auditLogService;

    /**
     * Log audit event
     *
     * @param auditEventRequest audit event details
     * @return AuditEventResponse with event ID and timestamp
     */
    @PostMapping("/audit/log")
    @Operation(summary = "Log audit event", description = "Stores audit event and returns event ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Success", content = @Content(schema = @Schema(implementation = AuditEventResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad Request - Validation failed")
    })
    public ResponseEntity<AuditEventResponse> logAuditEvent(
        @Valid @RequestBody AuditEventRequest auditEventRequest) {

        AuditEventResponse response = auditLogService.logAuditEvent(auditEventRequest);
        return ResponseEntity.ok(response);
    }
}