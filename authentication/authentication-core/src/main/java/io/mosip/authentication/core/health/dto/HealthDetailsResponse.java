package io.mosip.authentication.core.health.dto;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

/**
 * Health Details Response DTO
 *
 * @author Okey
 */
@Data
public class HealthDetailsResponse {

    private String status;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
    private LocalDateTime timestamp;

    private Map<String, String> metadata;

    private String configurableProperty;

    public HealthDetailsResponse() {
        this.timestamp = LocalDateTime.now();
    }
}