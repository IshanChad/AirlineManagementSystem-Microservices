package com.ishan.airline_core_services.repository;

import com.ishan.airline_core_services.model.Aircraft;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AircraftRepository extends JpaRepository<Aircraft, Long> {
    
    List<Aircraft> findByAirlineId(Long airlineId);
    
    boolean existsByCode(String code);
    
    Optional<Aircraft> findByIdAndAirlineId(Long id, Long airlineId);
}
