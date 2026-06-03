package com.cms.dto;

import java.util.List;

public record IncidentOfficerStatResponseDto(
        String title,
        List<String> name,
        List<Long> numberOfIncidents
) {
}
