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
@Transactional
public class ClientManagementRepositoryImpl implements ClientManagementRepository {
    private final ClientManagementLocalDataSource clientManagementLocalDataSource;
    private final UserMapper userMapper;
    private final ClientManagementMapper clientManagementMapper;
    private final EntityManager entityManager;

    ClientManagementRepositoryImpl(ClientManagementLocalDataSource clientManagementLocalDataSource, UserMapper userMapper, ClientManagementMapper clientManagementMapper, EntityManager entityManager) {
        this.clientManagementLocalDataSource = clientManagementLocalDataSource;
        this.userMapper = userMapper;
        this.clientManagementMapper = clientManagementMapper;
        this.entityManager = entityManager;
    }

    @Override
    public Optional<Client> saveClient(Client client) {
        if (client.getUserId() != null) {
            UserEntity userEntity = entityManager.getReference(UserEntity.class, client.getUserId());
            ClientEntity clientEntity = entityManager.getReference(ClientEntity.class, client.getUserId());
            clientEntity.setUserEntity(userEntity);
            clientEntity.setContactNumber(client.getContactNumber());
            clientEntity.setName(client.getName());
            clientEntity.setSurname(client.getSurname());
            SecurityCompanyEntity securityCompanyEntity = null;
            if (client.getSecurityCompanyId() != null) {
                securityCompanyEntity = entityManager.getReference(SecurityCompanyEntity.class, client.getSecurityCompanyId());
                clientEntity.setSecurityCompanyEntity(securityCompanyEntity);
            }
            Optional<ClientEntity> optional = this.clientManagementLocalDataSource.saveClientEntity(clientManagementMapper.mapToClientEntity(client, userEntity, securityCompanyEntity));
            return optional.map(clientManagementMapper::mapToClient);
        }
        return Optional.empty();
    }

    public Optional<Client> updateClient(Client client) {
        if (client.getUserId() != null) {
            UserEntity userEntity = entityManager.getReference(UserEntity.class, client.getUserId());
            ClientEntity clientEntity = entityManager.getReference(ClientEntity.class, client.getUserId());
            clientEntity.setUserEntity(userEntity);
            clientEntity.setContactNumber(client.getContactNumber());
            clientEntity.setName(client.getName());
            clientEntity.setSurname(client.getSurname());
            SecurityCompanyEntity securityCompanyEntity = null;
            if (client.getSecurityCompanyId() != null) {
                securityCompanyEntity = entityManager.getReference(SecurityCompanyEntity.class, client.getSecurityCompanyId());
                clientEntity.setSecurityCompanyEntity(securityCompanyEntity);
            }
            Optional<ClientEntity> optional = this.clientManagementLocalDataSource.saveClientEntity(clientEntity);
            return optional.map(clientManagementMapper::mapToClient);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Vehicle> fetchVehicleByZoneId(Long zoneId) {
        Optional<VehicleEntity> optional = clientManagementLocalDataSource.fetchVehicleByZoneId(zoneId);
        return optional.map(clientManagementMapper::mapToVehicle);
    }

    @Override
    public Optional<User> fetchUserById(Long userId) {
        DatabaseResponse<UserEntity> databaseResponse = clientManagementLocalDataSource.fetchUserById(userId);
        switch (databaseResponse) {
            case DatabaseResponse.Success<UserEntity> success -> {
                return Optional.of(userMapper.mapToUser(success.data()));
            }

            case DatabaseResponse.Error<UserEntity> error -> {
                return Optional.empty();
            }
        }
    }

    @Override
    public Optional<Address> saveAddress(Address address) {
        Optional<AddressEntity> optional = clientManagementLocalDataSource.saveAddressEntity(clientManagementMapper.mapToAddressEntity(address));
        return optional.map(clientManagementMapper::mapToAddress);
    }
}
