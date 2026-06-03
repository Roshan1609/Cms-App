package com.cms.dto;

import com.cms.enums.IncidentStatus;
import com.cms.enums.IncidentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record IncidentDto(
        @NotNull(message = "IncidentType cannot be null")
        IncidentType incidentType,
        @NotNull
        @NotBlank
        String progressDetails,
        @NotNull
        IncidentStatus incidentStatus) {
}
