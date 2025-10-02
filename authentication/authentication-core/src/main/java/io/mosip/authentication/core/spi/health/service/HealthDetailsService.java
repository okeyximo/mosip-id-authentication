package io.mosip.authentication.core.spi.health.service;

import io.mosip.authentication.core.health.dto.HealthDetailsResponse;
import org.springframework.boot.info.BuildProperties;

public interface HealthDetailsService {

    HealthDetailsResponse getHealthDetails(String healthStatus, String configurableProperty, BuildProperties buildProperties);
}
