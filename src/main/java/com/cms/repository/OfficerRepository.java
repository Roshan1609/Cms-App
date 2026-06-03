package com.cms.repository;

import com.cms.dto.IncidentOfficerStatJpqlRespDto;
import com.cms.model.Incident;
import com.cms.model.Officer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OfficerRepository extends JpaRepository<Officer,Integer> {
    Officer findByUserUsername(String officername);

    List<Officer> findByStationStationHeadUserUsername(String stationHeadUsername);

    @Query("""
            select o from Incident i
            join i.officer o
            where i.id=?1
            """)
    Officer getOfficerByIncidentId(int incidentid);

    @Query("""
           select i.officer.name as name,count(i.id) as numberOfIncident
                      from Incident i
                      group by i.officer.id
           """)
    List<IncidentOfficerStatJpqlRespDto> incidentbyOfficerStat();



//    @Query("""
//            select o
//            from Officer o
//            where o.station.stationHead.user.username=?1
//            """)
//    List<Officer> getOfficersByStationHead(String stationHeadUsername);

}
