package com.cms.repository;


import com.cms.dto.IncidentTypeJPQLRespDto;
import com.cms.enums.IncidentType;
import com.cms.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IncidentRepository extends JpaRepository<Incident,Integer> {
     /*
    IncidentRepository now has
    - findAll
    - findById
    - save
    - delete
    * */
    List<Incident> findByIncidentType(IncidentType incidentType);

    List<Incident> findByOfficerId(int officerId);

    List<Incident> findByOfficerUserUsername(String officerUsername);


    //stat-api repo
    @Query("""
            select i.incidentType as Incident_TYPE , count(i.id) as Number_of_IncidentType
                         from Incident i
                         group by i.incidentType
            """)
    List<IncidentTypeJPQLRespDto> getincidentTypecount();
}
