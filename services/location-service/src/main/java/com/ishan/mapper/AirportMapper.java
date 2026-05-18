package com.ishan.mapper;

import com.ishan.model.Airport;
import com.ishan.payload.request.AirportRequest;
import com.ishan.payload.response.AirportResponse;

public class AirportMapper {

    public static Airport toEntity(AirportRequest request) {
        if (request == null)
            return null;

        return Airport.builder()
                .iataCode(request.getIataCode())
                .name(request.getName())
                .timeZone(request.getTimeZone() != null ? request.getTimeZone().getId() : null)
                .address(request.getAddress())
                .geoCode(request.getGeoCode())
                .build();
    }

    public static AirportResponse toResponse(Airport airport) {
        if (airport == null)
            return null;
        return AirportResponse.builder()
                .id(airport.getId())
                .iataCode(airport.getIataCode())
                .name(airport.getName())
                .detailedName(airport.getDetailedName())
                .timeZone(airport.getTimeZone() != null ? java.time.ZoneId.of(airport.getTimeZone()) : null)
                .address(airport.getAddress())
                .geoCode(airport.getGeoCode())
                .cityResponse(CityMapper.toResponse((airport.getCity())))
                .build();
    }

    public static void updateEntity(AirportRequest request, Airport existingAirport) {
        if (request == null || existingAirport == null)
            return;

        if (request.getIataCode() != null) {
            existingAirport.setIataCode(request.getIataCode());
        }
        if (request.getName() != null) {
            existingAirport.setName(request.getName());
        }
        if (request.getTimeZone() != null) {
            existingAirport.setTimeZone(request.getTimeZone().getId());
        }
        if (request.getGeoCode() != null) {
            existingAirport.setGeoCode(request.getGeoCode());
        }

    }

}
