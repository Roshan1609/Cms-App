package com.cms.dto;

import com.cms.enums.IncidentStatus;
import com.cms.enums.IncidentType;

public record StationSuspectDto(
        String name,
        String contact,
        String city,
        IncidentType incidentType,
        IncidentStatus incidentStatus,
        String officerName,
        String stationTitle

) {
}
