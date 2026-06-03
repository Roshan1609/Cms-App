package com.cms.controller;


import com.cms.dto.StationIncidentDto;
import com.cms.model.Station;
import com.cms.service.StationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/station")
public class StationController {

    private final StationService stationService;
//reverse
    @GetMapping("by-incident/{incidentid}")
    public StationIncidentDto getStationByIncidentId(@PathVariable int incidentid)
    {
     return stationService.getStationByIncidentId(incidentid);
    }

}
