package com.cms.service;


import com.cms.dto.*;
import com.cms.enums.IncidentType;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.IncidentMapper;

import com.cms.model.Incident;
import com.cms.model.Officer;
import com.cms.repository.IncidentRepository;
import com.cms.repository.OfficerRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/*
To create a bean in spring boot we can use following annotations
for services class use @Service
for repositories , use @Repository
for all other classes including util use @Component
* */
@Service
@AllArgsConstructor
public class IncidentService {

    private IncidentRepository incidentRepository;

    private IncidentMapper incidentMapper;

    private OfficerService officerService;


    public List<Incident> getAll() {

        return incidentRepository.findAll();
    }

    public void add(IncidentDto incidentDto) {
        Incident incident = incidentMapper.mapToincident(incidentDto);
        incidentRepository.save(incident);
    }

    public Incident getById(int id) {
        return incidentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid Incident ID.."));
    }

    public void delete(int id) {
        getById(id); //validation
        incidentRepository.deleteById(id);
    }

    public void update(int id, Incident updatedincident) {
        Incident existingincident = getById(id);

        existingincident.setIncidentStatus(updatedincident.getIncidentStatus());
        existingincident.setIncidentType(updatedincident.getIncidentType());
        existingincident.setProgressDetails(updatedincident.getProgressDetails());

        incidentRepository.save(existingincident);
    }

    public IncidentRespDto getAllPageandSize(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Incident> pages = incidentRepository.findAll(pageable);
        return incidentMapper.mapEntityTODto(pages);
    }

    public List<Incident> getByIncidentType(IncidentType incidentType) {
        return incidentRepository.findByIncidentType(incidentType);
    }

    public void addIncidentwithOfficerID(int officerId, IncidentDto incidentDto) {
        //get the officer by ID
        Officer officer = officerService.getOfficerId(officerId);

        Incident incident = incidentMapper.mapToincident(incidentDto);

        //Set the officer_ID to the incident
        incident.setOfficer(officer);
        incidentRepository.save(incident);

    }

    public List<IncidentOfficerDto> getIncidentByOfficer(int officerId) {
        officerService.getOfficerId(officerId); //validating officer

        List<Incident> list = incidentRepository.findByOfficerId(officerId);
        //Incident incident=incidentMapper.mapDtotoEntity(list);  // initial passing value and getting output which is complex
        return list
                .stream()
                .map(incidentMapper::mapEntitytoDto)
                .toList();

    }

    public List<IncidentOfficerDto> getIncidentByOfficerName(String officername) {
        Officer officer=officerService.getByUsername(officername);

        List<Incident> list = incidentRepository.findByOfficerUserUsername(officername);
        return list.stream()
                .map(incidentMapper::mapEntitytoDto)
                .toList();
    }

    //stat-api Service
    public IncidentTypeStatDto getincidentTypecount() {

        List<IncidentTypeJPQLRespDto> list=incidentRepository.getincidentTypecount();

        List<IncidentType> type=list.
                stream()
                .map(IncidentTypeJPQLRespDto::type)
                .toList();

        List<Long> numberoftype=list.stream()
                .map(IncidentTypeJPQLRespDto::numberoftype)
                .toList();

        return new IncidentTypeStatDto(
                "Incident Type Stat",
                type,
                numberoftype
        );
    }
}