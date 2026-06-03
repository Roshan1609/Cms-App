package com.cms.service;

import com.cms.dto.StationIncidentDto;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.StationMapper;
import com.cms.model.Incident;
import com.cms.model.Officer;
import com.cms.model.Station;
import com.cms.repository.StationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class StationService {

    private final StationRepository stationRepository;
    private  IncidentService incidentService;
    private OfficerService officerService;

    //reverse
    public StationIncidentDto getStationByIncidentId(int incidentid) {
        Incident incident=incidentService.getById(incidentid);

        //get Station using incident ID
        Station station=stationRepository.getStationsByIncidentId(incidentid);

         // get officer for this incident
        Officer officer=officerService.getOfficerByIncidentId(incidentid);

        // convert station to IncidentStationDto
        return StationMapper.mapEntityTODto(station,officer);

    }

    public Station getById(int stationId) {
        return stationRepository.findById(stationId).
                orElseThrow(()->new ResourceNotFoundException("Invalid Station ID...."));
    }
}