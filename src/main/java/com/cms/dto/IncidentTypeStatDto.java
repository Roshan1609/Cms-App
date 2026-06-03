package com.cms.dto;

import com.cms.enums.IncidentType;

import java.util.List;

public record IncidentTypeStatDto(
        String title,
        List<IncidentType> incidentType,
        List<Long> typecount
) {
}
