package com.ishan.airline_core_services.service.Impl;

import com.ishan.airline_core_services.exception.ResourceNotFoundException;
import com.ishan.airline_core_services.mapper.AirlineMapper;
import com.ishan.airline_core_services.model.Airline;
import com.ishan.airline_core_services.repository.AirlineRepository;
import com.ishan.airline_core_services.service.AirlineService;
import com.ishan.enums.AirlineStatus;
import com.ishan.payload.request.AirlineRequest;
import com.ishan.payload.response.AirlineDropdownItem;
import com.ishan.payload.response.AirlineResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AirlineServiceImpl implements AirlineService {

    private final AirlineRepository airlineRepository;

    @Override
    public AirlineResponse createAirline(AirlineRequest request, Long ownerId) {
        Airline airline = AirlineMapper.toEntity(request, ownerId);
        Airline savedAirline = airlineRepository.save(airline);
        return AirlineMapper.toResponse(savedAirline);
    }

    @Override
    public AirlineResponse getAirlineByOwner(Long ownerId) {
        return airlineRepository.findByOwnerId(ownerId)
                .map(AirlineMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found with ownerId: " + ownerId));
    }

    @Override
    public AirlineResponse getAirlineById(Long id) {
        return airlineRepository.findById(id)
                .map(AirlineMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found with Id: " + id));
    }

    @Override
    public Page<AirlineResponse> getAllAirlines(Pageable pageable) {
        return airlineRepository.findAll(pageable)
                .map(AirlineMapper::toResponse);
    }

    @Override
    public AirlineResponse updateAirline(AirlineRequest request, Long ownerId) {
        Airline airline = airlineRepository.findByOwnerId(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found with ownerId: " + ownerId));

        AirlineMapper.updateEntityFromRequest(request, airline);
        return AirlineMapper.toResponse(airlineRepository.save(airline));
    }

    @Override
    public void deleteAirline(Long id, Long ownerId) {
        // Ensure the airline belongs to the owner before deleting
        Airline airline = airlineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found with Id: " + id));
        
        if (!airline.getOwnerId().equals(ownerId)) {
            throw new RuntimeException("Unauthorized: You do not own this airline");
        }

        airlineRepository.delete(airline);
    }

    @Override
    public AirlineResponse changeStausByAdmin(Long airlineId, AirlineStatus status) {
        Airline airline = airlineRepository.findById(airlineId)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found with Id: " + airlineId));

        airline.setStatus(status);
        return AirlineMapper.toResponse(airlineRepository.save(airline));
    }

    @Override
    public List<AirlineDropdownItem> getAllAirlinesDropdown() {
        return airlineRepository.findByStatus(AirlineStatus.ACTIVE)
                .stream()
                .map(a -> AirlineDropdownItem.builder()
                        .id(a.getId())
                        .iataCode(a.getIataCode())
                        .name(a.getName())
                        .icaoCode(a.getIcaoCode())
                        .logoUrl(a.getLogoUrl())
                        .build())
                .collect(Collectors.toList());
    }
}
