package za.co.watchdog.features.incidentManagement.domain.usecase;

import org.springframework.stereotype.Service;
import za.co.watchdog.common.domain.exception.ResourceNotFoundException;
import za.co.watchdog.common.domain.usecase.UseCase;
import za.co.watchdog.features.incidentManagement.domain.model.Admin;
import za.co.watchdog.features.incidentManagement.domain.model.Client;
import za.co.watchdog.features.incidentManagement.domain.repository.IncidentManagementRepository;

@Service
public class FetchAdminByUserIdUseCase implements UseCase<Long, Admin> {
    private final IncidentManagementRepository incidentManagementRepository;

    FetchAdminByUserIdUseCase(IncidentManagementRepository incidentManagementRepository) {
        this.incidentManagementRepository = incidentManagementRepository;
    }

    @Override
    public Admin execute(Long input) {
        return incidentManagementRepository.fetchAdminByUserId(input).orElseThrow(() -> new ResourceNotFoundException("Admin", "userId", input));
    }
}
