package com.ishan.airline_core_services.mapper;

import com.ishan.airline_core_services.model.Airline;
import com.ishan.embeddable.Support;
import com.ishan.payload.request.AirlineRequest;
import com.ishan.payload.response.AirlineResponse;
import com.ishan.enums.AirlineStatus;
import com.ishan.payload.response.AirlineDropdownItem;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AirlineMapper {

    public static Airline toEntity(AirlineRequest request, Long ownerId) {
        if (request == null)
            return null;

        Airline airline = Airline.builder()
                .iataCode(request.getIataCode())
                .icaoCode(request.getIcaoCode())
                .name(request.getName())
                .ownerId(ownerId)
                .alias(request.getAlias())
                .logoUrl(request.getLogoUrl())
                .website(request.getWebsite())
                .status(request.getStatus())
                .alliance(request.getAlliance())
                .headquartersCityId(request.getHeadquartersCityId())
                .build();

        if (request.getSupportEmail() != null
                || request.getSupportPhone() != null
                || request.getSupportHours() != null) {
            airline.setSupport(
                    Support.builder()
                            .email(request.getSupportEmail())
                            .phone(request.getSupportPhone())
                            .hours(request.getSupportHours())
                            .build());
        }

        return airline;
    }

    public static AirlineResponse toResponse(Airline airline) {
        if (airline == null)
            return null;

        return AirlineResponse.builder()
                .id(airline.getId())
                .iataCode(airline.getIataCode())
                .icaoCode(airline.getIcaoCode())
                .name(airline.getName())
                .ownerId(airline.getOwnerId())
                .alias(airline.getAlias())
                .logoUrl(airline.getLogoUrl())
                .website(airline.getWebsite())
                .status(airline.getStatus())
                .alliance(airline.getAlliance())
                .headquartersCityId(airline.getHeadquartersCityId())
                .updatedById(airline.getUpdatedById())
                .createdAt(airline.getCreatedAt())
                .updatedAt(airline.getUpdatedAt())
                .build();
    }

    public static void updateEntityFromRequest(AirlineRequest request, Airline airline) {
        if (request == null || airline == null)
            return;

        if (request.getIataCode() != null)
            airline.setIataCode(request.getIataCode());
        if (request.getIcaoCode() != null)
            airline.setIcaoCode(request.getIcaoCode());
        if (request.getName() != null)
            airline.setName(request.getName());
        if (request.getAlias() != null)
            airline.setAlias(request.getAlias());
        if (request.getLogoUrl() != null)
            airline.setLogoUrl(request.getLogoUrl());
        if (request.getWebsite() != null)
            airline.setWebsite(request.getWebsite());
        if (request.getStatus() != null)
            airline.setStatus(request.getStatus());
        if (request.getAlliance() != null)
            airline.setAlliance(request.getAlliance());
        if (request.getHeadquartersCityId() != null)
            airline.setHeadquartersCityId(request.getHeadquartersCityId());

        if (request.getSupportEmail() != null
                || request.getSupportPhone() != null
                || request.getSupportHours() != null) {
            airline.setSupport(
                    Support.builder()
                            .email(request.getSupportEmail())
                            .phone(request.getSupportPhone())
                            .hours(request.getSupportHours())
                            .build());
        }
    }
}
