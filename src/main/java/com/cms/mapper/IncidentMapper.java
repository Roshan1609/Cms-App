package com.cms.mapper;

import com.cms.dto.IncidentDto;
import com.cms.dto.IncidentOfficerDto;
import com.cms.dto.IncidentRespDto;
import com.cms.dto.OfficerStationHeadDto;
import com.cms.model.Incident;
import com.cms.model.Officer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class IncidentMapper{


    public Incident mapToincident(IncidentDto incidentDto)
    {
        Incident incident=new Incident();
        incident.setIncidentStatus(incidentDto.incidentStatus());
        incident.setIncidentType(incidentDto.incidentType());
        incident.setProgressDetails(incidentDto.progressDetails());
        return incident;

    }

    public IncidentRespDto  mapEntityTODto(Page<Incident> pages){

        long totalElements=pages.getTotalElements();
        int totalpages=pages.getTotalPages();
        List<Incident> list=pages.getContent();

        IncidentRespDto dto=new IncidentRespDto(
                totalElements,totalpages,list);
        return dto;
    }

    public IncidentOfficerDto mapEntitytoDto(Incident incident)
    {
        return new IncidentOfficerDto(
                incident.getId(),
                incident.getIncidentType(),
                incident.getIncidentStatus(),
                incident.getCreatedAt(),
                incident.getOfficer().getId(),
                incident.getOfficer().getName(),
                incident.getOfficer().getUser().getUsername()
        );
    }





}
