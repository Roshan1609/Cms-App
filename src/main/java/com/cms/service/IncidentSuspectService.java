package com.cms.service;

import com.cms.dto.GetSuspectByIncidentDto;
import com.cms.dto.IncidentSuspectDto;
import com.cms.dto.StationSuspectDto;
import com.cms.mapper.IncidentSuspectMapper;
import com.cms.model.Incident;
import com.cms.model.Incident_Suspect;
import com.cms.model.Station;
import com.cms.model.Suspect;
import com.cms.repository.IncidentSuspectRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class IncidentSuspectService {

    private final IncidentService incidentService;
    private final SuspectService suspectService;
    private final IncidentSuspectRepository incidentSuspectRepository;
    private final StationService stationService;

    public void add(int incidentId, int suspectId, IncidentSuspectDto dto) {
        // Step 1: Fetch Incident by given incidentId
        Incident incident=incidentService.getById(incidentId);
        // Step 2: Fetch Suspect by given suspectId
        Suspect suspect=suspectService.getById(suspectId);
        // Step 3: Map dto to IncidentSuspect entity
        Incident_Suspect incidentSuspect=IncidentSuspectMapper.mapDtoToIncidentSuspectEntity(dto);
        // Step 4: attach incident and suspect from step 1 and 2 to IncidentSuspect entity of step 3
        incidentSuspect.setIncident(incident);
        incidentSuspect.setSuspect(suspect);
        // Step 5: save IncidentSuspect entity in DB
        incidentSuspectRepository.save(incidentSuspect);
    }

    public List<GetSuspectByIncidentDto> getSuspectByIncidentID(int incidentId) {
        Incident incident=incidentService.getById(incidentId); // step 1 :validate the incident ID

        //step 2 : get the Incident_suspect beacuse it is connected to both incident and suspect
        List<Incident_Suspect> incidentSuspects=incidentSuspectRepository.findByIncidentId(incidentId);

        //step 3: map to the Incident_suspect entity to DTO
        return incidentSuspects
                .stream()
                .map(IncidentSuspectMapper:: mapDtoTOEntity)
                .toList();

    }

    public List<StationSuspectDto> getSuspectByStationId(int stationId) {
        //step 1 validate the StationId
        Station station=stationService.getById(stationId);

        /*
        Issue is : What is the return type and from which table
        solution : As the JPQL access is from Incident_suspect to station
        so List<Incident_Suspect> is taken as return type
        */
        List<Incident_Suspect> list=incidentSuspectRepository.getSuspectByStationId(stationId);

        //step 3: map to the Incident_suspect entity to DTO
        return list.stream()
                .map(IncidentSuspectMapper::mapEntityToDto)
                .toList();
    }
}
