package za.co.watchdog.features.clientManagement.domain.usecase;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import za.co.watchdog.common.data.local.database.model.UserEntity;
import za.co.watchdog.common.domain.exception.ResourceNotFoundException;
import za.co.watchdog.common.domain.model.AccountStatus;
import za.co.watchdog.common.domain.model.UserStatus;
import za.co.watchdog.features.clientManagement.domain.model.Client;
import za.co.watchdog.common.domain.model.User;
import za.co.watchdog.common.domain.usecase.UseCase;
import za.co.watchdog.features.clientManagement.domain.repository.ClientManagementRepository;

@Component
public class ClientOnboardingUseCase implements UseCase<Client, Client> {
    private final ClientManagementRepository clientManagementRepository;
    private final EntityManager entityManager;

    public ClientOnboardingUseCase(ClientManagementRepository clientManagementRepository, EntityManager entityManager) {
        this.clientManagementRepository = clientManagementRepository;
        this.entityManager = entityManager;
    }

    @Override
    public Client execute(Client input) {
        User user = this.clientManagementRepository.fetchUserById(input.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("ClientOnboarding", "userId", input.getUserId()));
        if (user.getAccountStatus() == AccountStatus.VERIFIED_PENDING_ONBOARDING && user.getUserStatus() == UserStatus.ACTIVE) {
            input.setUserId(user.getUserId());
            return this.clientManagementRepository.upsertClient(input).orElseThrow(() -> new ResourceNotFoundException("ClientOnboarding", "userId", user.getUserId()));
        } else {
            throw new ResourceNotFoundException("ClientOnboarding", "client", input);
        }
    }
}
