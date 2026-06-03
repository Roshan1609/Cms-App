package com.cms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record IncidentSuspectDto(
        @NotNull
        @NotBlank
        @Size(max = 500)
        String details
) {
}
