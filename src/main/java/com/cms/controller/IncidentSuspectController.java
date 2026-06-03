package com.cms.controller;

import com.cms.dto.GetSuspectByIncidentDto;
import com.cms.dto.IncidentSuspectDto;
import com.cms.dto.StationSuspectDto;
import com.cms.model.Suspect;
import com.cms.service.IncidentSuspectService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/incident/suspect")
public class IncidentSuspectController {

    private final IncidentSuspectService incidentSuspectService;

    @PostMapping("/add/{incident_id},{suspect_id}")
    public void add(@PathVariable int incident_id,
                    @PathVariable int suspect_id,
                    @Valid @RequestBody IncidentSuspectDto dto){
        incidentSuspectService.add(incident_id,suspect_id,dto);
    }

    @GetMapping("/by-incident/{incidentId}")
    public List<GetSuspectByIncidentDto> getSuspectByIncidentID(@PathVariable int incidentId)
    {
        return incidentSuspectService.getSuspectByIncidentID(incidentId);
    }

    @GetMapping("by-station/{stationId}")
    public List<StationSuspectDto> getSuspectByStationId(@PathVariable int stationId)
    {
        return incidentSuspectService.getSuspectByStationId(stationId);
    }
}
