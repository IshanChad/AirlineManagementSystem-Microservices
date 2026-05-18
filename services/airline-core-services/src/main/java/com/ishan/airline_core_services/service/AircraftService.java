package com.ishan.airline_core_services.service;

import com.ishan.payload.request.AircraftRequest;
import com.ishan.payload.response.AircraftResponse;
import java.util.List;

public interface AircraftService {
    
    AircraftResponse createAircraft(AircraftRequest request, Long ownerId);
    
    AircraftResponse getAircraftById(Long id);
    
    List<AircraftResponse> getAllAircraftsByOwnerId(Long ownerId);
    
    AircraftResponse updateAircraft(Long id, AircraftRequest request, Long ownerId);
    
    void deleteAircraft(Long id, Long ownerId);
}
