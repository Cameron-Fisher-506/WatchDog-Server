package za.co.watchdog.features.incidentManagement.presentation.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import za.co.watchdog.features.incidentManagement.domain.usecase.FetchActiveIncidentsBySecurityCompanyIdUseCase;
import za.co.watchdog.features.incidentManagement.presentation.controller.IncidentManagementController;

@Component
public class IncidentSweeperTask {
    private final IncidentManagementController incidentManagementController;
    private final FetchActiveIncidentsBySecurityCompanyIdUseCase fetchActiveIncidentsBySecurityCompanyIdUseCase;

    IncidentSweeperTask(IncidentManagementController incidentManagementController, FetchActiveIncidentsBySecurityCompanyIdUseCase fetchActiveIncidentsBySecurityCompanyIdUseCase) {
        this.incidentManagementController = incidentManagementController;
        this.fetchActiveIncidentsBySecurityCompanyIdUseCase = fetchActiveIncidentsBySecurityCompanyIdUseCase;
    }

    @Scheduled(fixedDelay = 10000, initialDelay = 30000)
    public void executeSweeper() {
        for(Long securityCompanyId: incidentManagementController.getSecurityCompanyIds()) {
            incidentManagementController.broadcastIncidentsToControlRoom(securityCompanyId, fetchActiveIncidentsBySecurityCompanyIdUseCase.execute(securityCompanyId));
        }
    }
}
