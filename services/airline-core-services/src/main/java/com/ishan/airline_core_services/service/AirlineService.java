package com.ishan.airline_core_services.service;

import com.ishan.enums.AirlineStatus;
import com.ishan.payload.request.AirlineRequest;
import com.ishan.payload.response.AirlineResponse;
import com.ishan.payload.response.AirlineDropdownItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface AirlineService {
    
    AirlineResponse createAirline(AirlineRequest request, Long ownerId);
    AirlineResponse getAirlineByOwner(Long ownerId);
    AirlineResponse getAirlineById(Long id);
    Page<AirlineResponse> getAllAirlines(Pageable pageable);
    AirlineResponse updateAirline(AirlineRequest request, Long ownerId);
    void deleteAirline(Long id, Long ownerId);

    AirlineResponse changeStausByAdmin(Long airlineId, AirlineStatus status);

    List<AirlineDropdownItem> getAllAirlinesDropdown();
}
