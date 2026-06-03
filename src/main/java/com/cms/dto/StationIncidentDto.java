package com.cms.dto;

public record StationIncidentDto(
        int stationId,
        String stationTitle,
        String stationHeadName,
        String officerName
) {
}
