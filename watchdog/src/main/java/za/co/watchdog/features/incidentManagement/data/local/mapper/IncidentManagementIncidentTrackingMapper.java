package za.co.watchdog.features.incidentManagement.data.local.mapper;

import org.springframework.stereotype.Component;
import za.co.watchdog.common.data.local.database.model.IncidentEntity;
import za.co.watchdog.common.data.local.database.model.IncidentTrackingEntity;
import za.co.watchdog.features.incidentManagement.domain.model.IncidentTracking;

@Component
public class IncidentManagementIncidentTrackingMapper {
    public IncidentTrackingEntity mapToIncidentTrackingEntity(IncidentTracking incidentTracking, IncidentEntity incidentEntity) {
        return IncidentTrackingEntity.builder()
                .incidentEntity(incidentEntity)
                .latitude(incidentTracking.getLatitude())
                .longitude(incidentTracking.getLongitude())
                .capturedAt(incidentTracking.getCreatedAt())
                .build();
    }

    public IncidentTracking mapToIncidentTracking(IncidentTrackingEntity incidentTrackingEntity) {
        return IncidentTracking.builder()
                .incidentId(incidentTrackingEntity.getIncidentEntity().getIncidentId())
                .latitude(incidentTrackingEntity.getLatitude())
                .longitude(incidentTrackingEntity.getLongitude())
                .createdAt(incidentTrackingEntity.getCapturedAt())
                .build();
    }
}
