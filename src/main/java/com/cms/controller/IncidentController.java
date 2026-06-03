package com.cms.controller;
import com.cms.dto.IncidentDto;
import com.cms.dto.IncidentOfficerDto;
import com.cms.dto.IncidentRespDto;
import com.cms.dto.IncidentTypeStatDto;
import com.cms.enums.IncidentType;
import com.cms.model.Incident;
import com.cms.service.IncidentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/*
 * In controller if you are creating REST APIs
 * then add
 * @RestController annotation which is a combo of
 * @Controller & @ResponseBody
 * But if you are using this controller to load java UI(jsp or Thymeleaf)
 * then use only @Controller
 * */

@RestController
@AllArgsConstructor
@RequestMapping("/api/incident")
public class IncidentController
{

    private IncidentService incidentService;

    @GetMapping("/all")
    public List<Incident> getAll()
    {
        return incidentService.getAll();
    }

    @GetMapping("/all/v2")
    public IncidentRespDto getAllV2(
            @RequestParam int page,
            @RequestParam int size)
    {
        return incidentService.getAllPageandSize(page,size);
    }

    @PostMapping("/add")
    public void add(@Valid @RequestBody IncidentDto incidentDto)
    {

        incidentService.add(incidentDto);
    }

    @PostMapping("/add/V2/{officerId}")
    public void addIncidentwithOfficerID(@Valid @RequestBody IncidentDto incidentDto,
                                         @PathVariable int officerId)
    {
        incidentService.addIncidentwithOfficerID(officerId,incidentDto);
    }

    @GetMapping("/get-one/{id}")
    public Incident getById(@PathVariable int id)
    {
            return incidentService.getById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable int id){
            incidentService.delete(id);
    }

    @PutMapping("/update/{id}")
    public void update(@PathVariable int id,@RequestBody Incident updatedincident){
            incidentService.update(id,updatedincident);
    }

    @GetMapping("/type")
    public List<Incident> getByIncidentType(@RequestParam IncidentType incidentType)
    {
        return incidentService.getByIncidentType(incidentType);
    }

    // Multi model starts here
    @GetMapping("/get/officer/{officerId}")
    public List<IncidentOfficerDto> getIncidentByOfficer(@PathVariable int officerId)
    {
        return incidentService.getIncidentByOfficer(officerId);
    }

    @GetMapping("/get/officername")
    public List<IncidentOfficerDto>  getIncidentByOfficerName(@RequestParam String officeuserrname)
    {
        return incidentService.getIncidentByOfficerName(officeuserrname);
    }

    //stat-API-2
    @GetMapping("/stats/type")
    public IncidentTypeStatDto getincidentTypecount()
    {
        return incidentService.getincidentTypecount();
    }



}
