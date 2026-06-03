package com.cms.service;

import com.cms.dto.IncidentOfficerStatJpqlRespDto;
import com.cms.dto.IncidentOfficerStatResponseDto;
import com.cms.dto.OfficerSignupDto;
import com.cms.dto.OfficerStationHeadDto;
import com.cms.enums.Role;
import com.cms.exception.ResourceNotFoundException;
import com.cms.mapper.IncidentMapper;
import com.cms.mapper.OfficerMapper;
import com.cms.model.Officer;
import com.cms.model.User;
import com.cms.repository.OfficerRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class OfficerService {

    private final IncidentMapper incidentMapper;
    private final OfficerRepository officerRepository;
    private final PasswordEncoder passwordEncoder;

    private final UserService userService;

    public Officer getOfficerId(int officerId) {
        return officerRepository.findById(officerId)
                .orElseThrow(
                ()-> new ResourceNotFoundException("Invalid Officer ID"));
    }

    public Officer getByUsername(String officername) {

        return officerRepository.findByUserUsername(officername);
    }

    public List<OfficerStationHeadDto> getOfficersByStationHead(String stationHeadUsername) {
        //JPQL
        //List<Officer> list = officerRepository.getOfficersByStationHead(stationHeadUsername);

        List<Officer> list=officerRepository.findByStationStationHeadUserUsername(stationHeadUsername);
        return list.stream()
                .map(OfficerMapper:: mapOfficerDtoToEntity)
                .toList();
    }

    //reverse
    public Officer getOfficerByIncidentId(int incidentid) {
       return officerRepository.getOfficerByIncidentId(incidentid);

    }

    public void add(OfficerSignupDto dto) {
        // Step 1: Extract user info:  username.password from dto
        String username=dto.username();
        String password=dto.password();

        // Step 2: Encode the password and assign Role
        String encodedpassword=passwordEncoder.encode(password);
        Role role= Role.OFFICER;
        User user=new User();
        user.setUsername(username);
        user.setPassword(encodedpassword);
        user.setRole(role);

        // Step 3: Save the user in DB
        user=userService.save(user);

        // Step 4: Prepare Officer object and attach user to it
        Officer officer=new Officer();
        officer.setName(dto.username());
        officer.setUser(user);

        // Step 5: Save officer having user, in DB
        officerRepository.save(officer);
    }

    public IncidentOfficerStatResponseDto incidentbyOfficerStat() {

        List<IncidentOfficerStatJpqlRespDto> list=officerRepository.incidentbyOfficerStat();

        //Convert List<IncidentOfficerStatJpqlRespDto> to IncidentOfficerStatResponseDto
        List<String> name=list
                            .stream()
                            .map(IncidentOfficerStatJpqlRespDto::name)
                            .toList();

        List<Long> numberofincidents=list
                                        .stream()
                                        .map(IncidentOfficerStatJpqlRespDto::numberOfIncidents)
                                        .toList();

        return new IncidentOfficerStatResponseDto(
                "Officer Stat By Incident",
                name,
                numberofincidents
        );
    }
}
