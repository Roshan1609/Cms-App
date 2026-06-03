package com.cms.dto;

import com.cms.enums.IncidentStatus;
import com.cms.enums.IncidentType;

public record GetSuspectByIncidentDto(
        IncidentType incidentType,
        IncidentStatus incidentStatus,
        String progressDetails,
        int id,
        String name,
        String contact

) {
}
