package za.co.watchdog.features.clientManagement.data.repository;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import za.co.watchdog.common.data.local.common.DatabaseResponse;
import za.co.watchdog.common.data.local.database.model.*;
import za.co.watchdog.common.data.local.mapper.UserMapper;
import za.co.watchdog.common.domain.model.User;
import za.co.watchdog.features.clientManagement.data.local.dataSource.ClientManagementLocalDataSource;
import za.co.watchdog.features.clientManagement.data.local.mapper.ClientManagementMapper;
import za.co.watchdog.features.clientManagement.domain.model.Address;
import za.co.watchdog.features.clientManagement.domain.model.Client;
import za.co.watchdog.features.clientManagement.domain.model.Vehicle;
import za.co.watchdog.features.clientManagement.domain.repository.ClientManagementRepository;

import java.util.Optional;

@Component
public class ClientManagementRepositoryImpl implements ClientManagementRepository {
    private final ClientManagementLocalDataSource clientManagementLocalDataSource;

    ClientManagementRepositoryImpl(ClientManagementLocalDataSource clientManagementLocalDataSource, UserMapper userMapper, ClientManagementMapper clientManagementMapper, EntityManager entityManager) {
        this.clientManagementLocalDataSource = clientManagementLocalDataSource;
    }

    @Override
    public Optional<Client> saveClient(Client client) {
        return this.clientManagementLocalDataSource.saveClient(client);
    }

    @Override
    public Optional<Client> updateClient(Client client) {
        return this.clientManagementLocalDataSource.updateClient(client);
    }

    @Override
    public Optional<Vehicle> fetchVehicleByZoneId(Long zoneId) {
        return clientManagementLocalDataSource.fetchVehicleByZoneId(zoneId);
    }

    @Override
    public Optional<User> fetchUserById(Long userId) {
        DatabaseResponse<User> databaseResponse = clientManagementLocalDataSource.fetchUserById(userId);
        switch (databaseResponse) {
            case DatabaseResponse.Success<User> success -> {
                return Optional.of(success.data());
            }

            case DatabaseResponse.Error<User> error -> {
                return Optional.empty();
            }
        }
    }

    @Override
    public Optional<Address> saveAddress(Address address) {
        return clientManagementLocalDataSource.saveAddress(address);
    }
}
