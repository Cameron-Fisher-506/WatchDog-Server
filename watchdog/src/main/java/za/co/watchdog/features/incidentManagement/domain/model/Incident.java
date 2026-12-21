package za.co.watchdog.features.incidentManagement.domain.model;

import lombok.Builder;
import lombok.Data;
import za.co.watchdog.common.domain.model.IncidentStatus;
import za.co.watchdog.common.domain.model.TriggerSource;

import java.time.Instant;

@Data
@Builder
public class Incident {
    private Long incidentId;
    private Long clientId;
    private Long securityCompanyId;
    private Long patrolId;
    private Long addressId;
    private IncidentStatus incidentStatus;
    private TriggerSource triggerSource;
    private Instant createdAt;
}
