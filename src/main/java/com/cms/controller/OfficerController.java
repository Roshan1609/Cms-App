package com.cms.controller;

import com.cms.dto.IncidentOfficerStatResponseDto;
import com.cms.dto.OfficerSignupDto;
import com.cms.dto.OfficerStationHeadDto;
import com.cms.model.Officer;
import com.cms.service.OfficerService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/officer")
public class OfficerController {

    private OfficerService officerService;
    @GetMapping("/by-station-head")
    public List<OfficerStationHeadDto> getOfficersByStationHead(@RequestParam String stationHeadUsername){
        return officerService.getOfficersByStationHead(stationHeadUsername);

    }

    //SignUp--Officer
    @PostMapping("/add")
    public void add(@RequestBody OfficerSignupDto officerSignupDto)
    {
        officerService.add(officerSignupDto);
    }

    //Stat-Api-1
    @GetMapping("by-incident/stat")
    public IncidentOfficerStatResponseDto incidentbyOfficerStat(){
        return officerService.incidentbyOfficerStat();
    }
}
