package io.mosip.authentication.core.auditLog.dto;

import javax.validation.constraints.NotBlank;

import lombok.Data;

/**
 * Audit Event Request DTO
 * 
 * @author Okey
 */
@Data
public class AuditEventRequest {
    
    @NotBlank(message = "eventType is mandatory")
    private String eventType;
    
    private String description;
    
    @NotBlank(message = "userId is mandatory")
    private String userId;
}