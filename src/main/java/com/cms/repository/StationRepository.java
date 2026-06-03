package com.cms.repository;

import com.cms.model.Station;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StationRepository extends JpaRepository<Station,Integer> {

    @Query("""
           select s from Incident i
                      join i.officer o
                      join o.station s
                      where i.id=?1
           """)
    Station getStationsByIncidentId(int incidentId);
}
