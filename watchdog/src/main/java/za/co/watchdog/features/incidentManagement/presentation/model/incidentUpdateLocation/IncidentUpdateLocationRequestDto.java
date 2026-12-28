package za.co.watchdog.features.incidentManagement.presentation.model.incidentUpdateLocation;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class IncidentUpdateLocationRequestDto {
    private Long incidentId;
    private String latitude;
    private String longitude;
}
