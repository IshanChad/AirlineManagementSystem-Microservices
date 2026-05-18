package com.ishan.airline_core_services.service.Impl;

import com.ishan.airline_core_services.exception.ResourceNotFoundException;
import com.ishan.airline_core_services.mapper.AircraftMapper;
import com.ishan.airline_core_services.model.Aircraft;
import com.ishan.airline_core_services.model.Airline;
import com.ishan.airline_core_services.repository.AircraftRepository;
import com.ishan.airline_core_services.repository.AirlineRepository;
import com.ishan.airline_core_services.service.AircraftService;
import com.ishan.payload.request.AircraftRequest;
import com.ishan.payload.response.AircraftResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AircraftServiceImpl implements AircraftService {
   
    private final AircraftRepository aircraftRepository;
    private final AirlineRepository airlineRepository;

    @Override
    public AircraftResponse createAircraft(AircraftRequest request, Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found with ownerId: " + ownerId));
        
        if (aircraftRepository.existsByCode(request.getAircraftCode())) {
            throw new RuntimeException("Aircraft with code " + request.getAircraftCode() + " already exists");
        }

        Aircraft aircraft = AircraftMapper.toAircraft(request, airline);
        
        // Logical check: total seats shouldn't exceed seating capacity
        if (aircraft.getTotalSeatingCapacity() > aircraft.getSeatingCapacity()) {
            throw new RuntimeException("Total seats specified exceed the aircraft seating capacity");
        }
        
        return AircraftMapper.toAircraftResponse(aircraftRepository.save(aircraft));
    }

    @Override
    public AircraftResponse getAircraftById(Long id) {
        Aircraft aircraft = aircraftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft not found with Id: " + id));
        return AircraftMapper.toAircraftResponse(aircraft);
    }

    @Override
    public List<AircraftResponse> getAllAircraftsByOwnerId(Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found for owner: " + ownerId));
        
        return aircraftRepository.findByAirlineId(airline.getId()).stream()
                .map(AircraftMapper::toAircraftResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AircraftResponse updateAircraft(Long id, AircraftRequest request, Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found with ownerId: " + ownerId));
        
        Aircraft aircraft = aircraftRepository.findByIdAndAirlineId(id, airline.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft not found with Id: " + id + " for this airline"));

        if (request.getAircraftCode() != null && !request.getAircraftCode().equals(aircraft.getCode()) 
                && aircraftRepository.existsByCode(request.getAircraftCode())) {
            throw new RuntimeException("Aircraft with code " + request.getAircraftCode() + " already exists");
        }
        
        AircraftMapper.updateEntity(aircraft, request);
        return AircraftMapper.toAircraftResponse(aircraftRepository.save(aircraft));
    }

    @Override
    public void deleteAircraft(Long id, Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found with ownerId: " + ownerId));
        
        Aircraft aircraft = aircraftRepository.findByIdAndAirlineId(id, airline.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft not found with Id: " + id + " for this airline"));

        aircraftRepository.delete(aircraft);
    }
}
