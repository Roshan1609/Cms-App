package com.cms.dto;

import com.cms.enums.IncidentType;

public record IncidentTypeJPQLRespDto(
        IncidentType type,
        long numberoftype
) {
}
