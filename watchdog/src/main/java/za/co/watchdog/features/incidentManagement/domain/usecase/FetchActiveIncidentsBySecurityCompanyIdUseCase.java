package za.co.watchdog.features.incidentManagement.domain.usecase;

import org.springframework.stereotype.Service;
import za.co.watchdog.common.domain.usecase.UseCase;
import za.co.watchdog.features.incidentManagement.domain.model.Incident;
import za.co.watchdog.features.incidentManagement.domain.repository.IncidentManagementRepository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class FetchActiveIncidentsBySecurityCompanyIdUseCase implements UseCase<Long, List<Incident>> {
    private final IncidentManagementRepository incidentManagementRepository;

    FetchActiveIncidentsBySecurityCompanyIdUseCase(IncidentManagementRepository incidentManagementRepository) {
        this.incidentManagementRepository = incidentManagementRepository;
    }

    @Override
    public List<Incident> execute(Long input) {
        Optional<List<Incident>> incidents = incidentManagementRepository.fetchActiveIncidentsBySecurityCompanyId(input);
        return incidents.orElse(Collections.emptyList());
    }
}
