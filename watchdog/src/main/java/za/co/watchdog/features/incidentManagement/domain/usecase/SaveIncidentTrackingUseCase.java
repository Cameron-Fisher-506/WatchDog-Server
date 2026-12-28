package za.co.watchdog.features.incidentManagement.domain.usecase;

import org.springframework.stereotype.Service;
import za.co.watchdog.common.domain.exception.ResourceNotFoundException;
import za.co.watchdog.common.domain.usecase.UseCase;
import za.co.watchdog.features.incidentManagement.domain.model.IncidentTracking;
import za.co.watchdog.features.incidentManagement.domain.repository.IncidentManagementRepository;
import java.time.Instant;

@Service
public class SaveIncidentTrackingUseCase implements UseCase<IncidentTracking, IncidentTracking> {
    private final IncidentManagementRepository incidentManagementRepository;

    SaveIncidentTrackingUseCase(IncidentManagementRepository incidentManagementRepository) {
        this.incidentManagementRepository = incidentManagementRepository;
    }

    @Override
    public IncidentTracking execute(IncidentTracking input) {
        input.setCreatedAt(Instant.now());
        return incidentManagementRepository.saveIncidentTracking(input).orElseThrow(() -> new ResourceNotFoundException("IncidentTracking", "IncidentTracking", input));
    }
}
