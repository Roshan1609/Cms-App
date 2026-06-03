package com.cms.mapper;


import com.cms.dto.StationIncidentDto;
import com.cms.model.Incident;
import com.cms.model.Officer;
import com.cms.model.Station;
import org.springframework.stereotype.Component;

@Component

public class StationMapper {

    public static  StationIncidentDto mapEntityTODto(Station station, Officer officer)
    {
        return new StationIncidentDto(
                station.getId(),
                station.getStationTitle(),
                station.getStationHead().getName(),
                officer.getName()
        );
    }
}
