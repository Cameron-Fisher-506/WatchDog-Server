package za.co.watchdog.features.incidentManagement.presentation.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import za.co.watchdog.common.domain.model.User;
import za.co.watchdog.common.domain.usecase.FetchCurrentUserByUsernameUseCase;
import za.co.watchdog.common.presentation.common.ApiSuccessResponse;
import za.co.watchdog.features.incidentManagement.domain.model.Admin;
import za.co.watchdog.features.incidentManagement.domain.model.Client;
import za.co.watchdog.features.incidentManagement.domain.model.IncidentTracking;
import za.co.watchdog.features.incidentManagement.domain.usecase.*;
import za.co.watchdog.features.incidentManagement.domain.usecase.createIncident.CreateIncidentUseCase;
import za.co.watchdog.features.incidentManagement.domain.usecase.createIncident.model.CreateIncidentInput;
import za.co.watchdog.features.incidentManagement.domain.usecase.createIncident.model.CreateIncidentOutput;
import za.co.watchdog.features.incidentManagement.presentation.mapper.IncidentPresentationMapper;
import za.co.watchdog.features.incidentManagement.presentation.model.incident.IncidentRequestDto;
import za.co.watchdog.features.incidentManagement.presentation.model.incident.IncidentResponseDto;
import za.co.watchdog.features.incidentManagement.presentation.model.incidentUpdateLocation.IncidentUpdateLocationRequestDto;
import za.co.watchdog.features.incidentManagement.presentation.model.incidentUpdateLocation.IncidentUpdateLocationResponseDto;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("api/v1/incident-management")
public class IncidentManagementController {
    private final CreateIncidentUseCase createIncidentUseCase;
    private final FetchCurrentUserByUsernameUseCase fetchCurrentUserByUsernameUseCase;
    private final FetchAdminByUserIdUseCase fetchAdminByUserIdUseCase;
    private final SaveIncidentTrackingUseCase saveIncidentTrackingUseCase;
    private final IncidentPresentationMapper incidentPresentationMapper;
    private final Map<Long, List<SseEmitter>> companySseEmitters = new ConcurrentHashMap<>();

    IncidentManagementController(
            CreateIncidentUseCase createIncidentUseCase,
            FetchCurrentUserByUsernameUseCase fetchCurrentUserByUsernameUseCase,
            FetchAdminByUserIdUseCase fetchAdminByUserIdUseCase,
            SaveIncidentTrackingUseCase saveIncidentTrackingUseCase,
            IncidentPresentationMapper incidentPresentationMapper
    ) {
        this.createIncidentUseCase = createIncidentUseCase;
        this.fetchCurrentUserByUsernameUseCase = fetchCurrentUserByUsernameUseCase;
        this.fetchAdminByUserIdUseCase = fetchAdminByUserIdUseCase;
        this.saveIncidentTrackingUseCase = saveIncidentTrackingUseCase;
        this.incidentPresentationMapper = incidentPresentationMapper;
    }

    @GetMapping(value = "/control-room/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter streamIncidents() throws Exception {
        User user = fetchCurrentUserByUsernameUseCase.execute(null);
        Admin admin = fetchAdminByUserIdUseCase.execute(user.getUserId());

        SseEmitter sseEmitter = new SseEmitter(0L);

        if (admin.getSecurityCompanyId() != null) {
            companySseEmitters
                    .computeIfAbsent(admin.getSecurityCompanyId(), k -> new CopyOnWriteArrayList<>())
                    .add(sseEmitter);
        } else {
            throw new AccessDeniedException("Access denied");
        }

        Runnable removeEmitter = () -> {
            List<SseEmitter> sseEmitters = companySseEmitters.get(admin.getSecurityCompanyId());
            if (sseEmitters != null) {
                sseEmitters.remove(sseEmitter);
                if (sseEmitters.isEmpty()) {
                    companySseEmitters.remove(admin.getSecurityCompanyId());
                }
            }
        };


        sseEmitter.onCompletion(removeEmitter);
        sseEmitter.onTimeout(removeEmitter);
        sseEmitter.onError((ex) -> removeEmitter.run());

        try {
            sseEmitter.send(SseEmitter.event().name("INIT").data("Connected to WatchDog Live Stream"));
        } catch(IOException e) {
            removeEmitter.run();
        }

        return sseEmitter;
    }

    public void broadcastIncidentsToControlRoom(Long securityCompanyId, Object data) {
        List<SseEmitter> sseEmitters = companySseEmitters.get(securityCompanyId);
        if (sseEmitters == null || sseEmitters.isEmpty()) {
            return;
        }
        List<SseEmitter> deadEmitters = new CopyOnWriteArrayList<>();

        for (SseEmitter sseEmitter: sseEmitters) {
            try {
                sseEmitter.send(SseEmitter.event()
                        .name("INCIDENT_ALERT")
                        .id(String.valueOf(System.currentTimeMillis()))
                        .data(data, MediaType.APPLICATION_JSON)
                );
            } catch(IOException e) {
                deadEmitters.add(sseEmitter);
            }
        }

        sseEmitters.removeAll(deadEmitters);
        if (sseEmitters.isEmpty()) {
            companySseEmitters.remove(securityCompanyId);
        }
    }

    public Set<Long> getSecurityCompanyIds() {
        return companySseEmitters.keySet();
    }

    @PostMapping("/incident")
    ResponseEntity<ApiSuccessResponse<IncidentResponseDto>> sendIncident(@RequestBody IncidentRequestDto incidentRequestDto) {
        CreateIncidentInput createIncidentInput = incidentPresentationMapper.mapToCreateIncidentInput(incidentRequestDto);
        CreateIncidentOutput createIncidentOutput = createIncidentUseCase.execute(createIncidentInput);
        //TODO: By default clients contacts need to be notified regardless of being linked to a company
        //TODO: Create a use case to notify the clients contacts
        return new ResponseEntity<>(ApiSuccessResponse.ok(incidentPresentationMapper.mapToIncidentResponseDto(createIncidentOutput)), HttpStatus.OK);
    }

    @PostMapping("/update-location")
    ResponseEntity<ApiSuccessResponse<IncidentUpdateLocationResponseDto>> updateLocation(@RequestBody IncidentUpdateLocationRequestDto incidentUpdateLocationRequestDto) {
        IncidentTracking incidentTracking = saveIncidentTrackingUseCase.execute(incidentPresentationMapper.mapToIncidentTracking(incidentUpdateLocationRequestDto));
        return new ResponseEntity<>(ApiSuccessResponse.ok(incidentPresentationMapper.mapToIncidentUpdateLocationResponseDto(incidentTracking)), HttpStatus.OK);
    }
}
