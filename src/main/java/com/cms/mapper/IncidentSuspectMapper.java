package com.cms.mapper;

import com.cms.dto.GetSuspectByIncidentDto;
import com.cms.dto.IncidentSuspectDto;
import com.cms.dto.StationSuspectDto;
import com.cms.model.Incident_Suspect;

import java.util.List;

public class IncidentSuspectMapper {
    public static Incident_Suspect mapDtoToIncidentSuspectEntity(IncidentSuspectDto dto) {

        Incident_Suspect incidentSuspect=new Incident_Suspect();
        incidentSuspect.setDetails(dto.details());

        return incidentSuspect;
    }

    public static GetSuspectByIncidentDto mapDtoTOEntity(Incident_Suspect incidentSuspect) {
        return new GetSuspectByIncidentDto(
                incidentSuspect.getIncident().getIncidentType(),
                incidentSuspect.getIncident().getIncidentStatus(),
                incidentSuspect.getIncident().getProgressDetails(),
                incidentSuspect.getSuspect().getId(),
                incidentSuspect.getSuspect().getName(),
                incidentSuspect.getSuspect().getContact()
        );
    }

    public static StationSuspectDto mapEntityToDto(Incident_Suspect incidentSuspect) {
        return new StationSuspectDto(
                incidentSuspect.getSuspect().getName(),
                incidentSuspect.getSuspect().getContact(),
                incidentSuspect.getSuspect().getCity(),
                incidentSuspect.getIncident().getIncidentType(),
                incidentSuspect.getIncident().getIncidentStatus(),
                incidentSuspect.getIncident().getOfficer().getName(),
                incidentSuspect.getIncident().getOfficer().getStation().getStationTitle()
        );
    }
}
