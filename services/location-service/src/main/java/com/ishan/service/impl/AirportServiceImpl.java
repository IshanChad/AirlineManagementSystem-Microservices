package com.ishan.service.impl;

import com.ishan.mapper.AirportMapper;
import com.ishan.model.Airport;
import com.ishan.model.City;
import com.ishan.payload.request.AirportRequest;
import com.ishan.payload.response.AirportResponse;
import com.ishan.repository.AirportRepository;
import com.ishan.repository.CityRepository;
import com.ishan.service.AirportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AirportServiceImpl implements AirportService {


    private final AirportRepository airportRepository;
    private final CityRepository cityRepository;

    @Override
    public AirportResponse createAirport(AirportRequest request) {

        if(airportRepository.findByIataCode(request.getIataCode()).isPresent()){
            throw new RuntimeException("Airport with Iata Code already exists");
        }

        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(()->new RuntimeException("City not found"));
        Airport airport = AirportMapper.toEntity(request);
        airport.setCity(city);

        Airport savedAirport = airportRepository.save(airport);

        return AirportMapper.toResponse(savedAirport);
    }

    @Override
    public AirportResponse getAirportById(Long id) {
        Airport airport = airportRepository.findById(id).orElseThrow(
                ()->new RuntimeException("airport not exist with provided id")
        );
        return AirportMapper.toResponse(airport);
    }

    @Override
    public List<AirportResponse> getAllAirports() {
        return airportRepository.findAll().stream()
                .map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AirportResponse updateAirport(Long id, AirportRequest request) {

        Airport existingAirport = airportRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("airport not exist with id " + id)
        );
        if(request.getIataCode()!=null
        && !existingAirport.getIataCode().equals(request.getIataCode())
        && airportRepository.findByIataCode(request.getIataCode()).isPresent()){
            throw new RuntimeException("Airport with Iata Code already exist");
        }
        AirportMapper.updateEntity(request, existingAirport);
        Airport updatedAirport=airportRepository.save(existingAirport);
        return AirportMapper.toResponse(updatedAirport);
    }

    @Override
    public void deleteAirport(Long id) {
        Airport airport = airportRepository.findById(id).orElseThrow(
                ()->new RuntimeException("airport not exist with provided id")
        );
        airportRepository.delete(airport);
    }

    @Override
    public List<AirportResponse> getAirportByCityId(Long cityId) {

        return airportRepository.findByCityId(cityId).stream()
                .map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }
}
