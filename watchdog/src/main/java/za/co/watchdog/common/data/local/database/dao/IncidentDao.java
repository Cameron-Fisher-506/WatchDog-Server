package za.co.watchdog.common.data.local.database.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import za.co.watchdog.common.data.local.database.model.IncidentEntity;
import za.co.watchdog.common.domain.model.IncidentStatus;

import java.util.List;
import java.util.Optional;

@Repository
public interface IncidentDao extends JpaRepository<IncidentEntity, Long> {
    @Query("""
           SELECT incident
           FROM IncidentEntity incident
           WHERE incident.securityCompanyEntity.securityCompanyId = :securityCompanyId
             AND (incident.incidentStatus NOT IN :excludedStatuses OR incident.incidentStatus IS NULL)
           """)
    List<IncidentEntity> findActiveIncidentsBySecurityCompanyId(
            @Param("securityCompanyId") Long securityCompanyId,
            @Param("excludedStatuses") List<IncidentStatus> excludedStatuses
    );
}
