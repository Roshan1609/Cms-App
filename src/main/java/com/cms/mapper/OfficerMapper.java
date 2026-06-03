package com.cms.mapper;

import com.cms.dto.OfficerStationHeadDto;
import com.cms.model.Officer;
import org.springframework.stereotype.Component;

@Component
public class OfficerMapper {
    public static OfficerStationHeadDto mapOfficerDtoToEntity(Officer officer)
    {
        return new OfficerStationHeadDto(
                officer.getId(),
                officer.getName(),
                officer.getStation().getStationTitle(),
                officer.getStation().getStationHead().getId(),
                officer.getStation().getStationHead().getName()
        );
    }
}
