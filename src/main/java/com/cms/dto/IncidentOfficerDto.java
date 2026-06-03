package com.cms.dto;

import com.cms.enums.IncidentStatus;
import com.cms.enums.IncidentType;

import java.time.Instant;

public record IncidentOfficerDto(
        int id,
        IncidentType incidentType,
        IncidentStatus incidentStatus,
        Instant createdAt,
        int officerId,
        String officerName,
        String userName

) {
}
