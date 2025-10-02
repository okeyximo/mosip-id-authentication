package io.mosip.authentication.common.service.repository;

import io.mosip.authentication.common.service.entity.AuditEventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


/**
 * Repository for Audit Event entities
 *
 * @author Okey
 */
@Repository
public interface AuditEventRepository extends JpaRepository<AuditEventEntity, Long> {

}