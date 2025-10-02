package io.mosip.authentication.core.auditLog.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

/**
 * Audit Event Response DTO
 * 
 * @author Okey
 */
@Data
public class AuditEventResponse {
    
    private String eventId;
    
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private LocalDateTime timestamp;
    
    private String status;
    
    public AuditEventResponse() {
        this.timestamp = LocalDateTime.now();
        this.status = "SUCCESS";
    }
}