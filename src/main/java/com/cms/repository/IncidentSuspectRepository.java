package com.cms.repository;


import com.cms.model.Incident_Suspect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IncidentSuspectRepository extends JpaRepository<Incident_Suspect,Integer> {

    List<Incident_Suspect> findByIncidentId(int incidentId);

    @Query("""
          select  s from Incident_Suspect s
                    join s.incident i
                    join i.officer o
                    join o.station st
                    where st.id=?1
          """)
    List<Incident_Suspect> getSuspectByStationId(int stationId);

    /* DTO PROJECTION
      @Query("""
            select new com.cms.dto.SuspectDtoV2(
            s.name,
            s.contact,
            s.city,
            i.incidentType,
            i.incidentStatus,
            o.name,
            stn.stationTitle)
            from IncidentSuspect ins
            join ins.suspect s
            join ins.incident i
            join i.officer o
            join o.station stn
            where stn.id=?1
            """)
    List<SuspectDtoV2> getALLSuspectsByStation(int stationId); // DTO projection from JPQL
     */
}
