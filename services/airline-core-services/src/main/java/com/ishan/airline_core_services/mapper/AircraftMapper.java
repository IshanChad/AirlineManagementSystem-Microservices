package com.ishan.airline_core_services.mapper;

import com.ishan.airline_core_services.model.Aircraft;
import com.ishan.airline_core_services.model.Airline;
import com.ishan.enums.AircraftStatus;
import com.ishan.payload.request.AircraftRequest;
import com.ishan.payload.response.AircraftResponse;

public class AircraftMapper {
    
    public static Aircraft toAircraft(AircraftRequest request, Airline airline){
        if(request == null) return null;
        
        return Aircraft.builder()
                .code(request.getAircraftCode())
                .model(request.getAircraftModel())
                .manufacturer(request.getAircraftManufacturer())
                .seatingCapacity(request.getCapacity())
                .economySeats(request.getEconomySeats())
                .businessSeats(request.getBusinessSeats())
                .firstClassSeats(request.getFirstClassSeats())
                .range(request.getRange())
                .cruisingSpeedKmh(request.getCruisingSpeed())
                .yearOfManufacture(request.getYearOfManufacture())
                .registrationDate(request.getRegistrationDate())
                .nextMaintenanceDate(request.getNextMaintenanceDate())
                .operatingAirlineId(request.getOperatingAirlineId())
                .currentAirportId(request.getCurrentAirportId())
                .airline(airline)
                .status(request.getStatus() != null ? AircraftStatus.valueOf(request.getStatus().toUpperCase()) : AircraftStatus.ACTIVE)
                .build();
    }

    public static AircraftResponse toAircraftResponse(Aircraft aircraft){
        if(aircraft == null) return null;

        return AircraftResponse.builder()
                .id(aircraft.getId())
                .aircraftCode(aircraft.getCode())
                .aircraftModel(aircraft.getModel())
                .aircraftManufacturer(aircraft.getManufacturer())
                .status(aircraft.getStatus() != null ? aircraft.getStatus().name() : null)
                .capacity(aircraft.getSeatingCapacity())
                .economySeats(aircraft.getEconomySeats())
                .businessSeats(aircraft.getBusinessSeats())
                .firstClassSeats(aircraft.getFirstClassSeats())
                .range(aircraft.getRange())
                .cruisingSpeed(aircraft.getCruisingSpeedKmh())
                .yearOfManufacture(aircraft.getYearOfManufacture())
                .registrationDate(aircraft.getRegistrationDate())
                .nextMaintenanceDate(aircraft.getNextMaintenanceDate())
                .operatingAirlineId(aircraft.getOperatingAirlineId())
                .currentAirportId(aircraft.getCurrentAirportId())
                .build();
    }

    public static void updateEntity(Aircraft aircraft, AircraftRequest request){
        if(request == null || aircraft == null) return;

        if(request.getAircraftCode() != null) aircraft.setCode(request.getAircraftCode());
        if(request.getAircraftModel() != null) aircraft.setModel(request.getAircraftModel());
        if(request.getAircraftManufacturer() != null) aircraft.setManufacturer(request.getAircraftManufacturer());
        if(request.getStatus() != null) aircraft.setStatus(AircraftStatus.valueOf(request.getStatus().toUpperCase()));
        if(request.getCapacity() != null) aircraft.setSeatingCapacity(request.getCapacity());
        if(request.getEconomySeats() != null) aircraft.setEconomySeats(request.getEconomySeats());
        if(request.getBusinessSeats() != null) aircraft.setBusinessSeats(request.getBusinessSeats());
        if(request.getFirstClassSeats() != null) aircraft.setFirstClassSeats(request.getFirstClassSeats());
        if(request.getRange() != null) aircraft.setRange(request.getRange());
        if(request.getCruisingSpeed() != null) aircraft.setCruisingSpeedKmh(request.getCruisingSpeed());
        if(request.getYearOfManufacture() != null) aircraft.setYearOfManufacture(request.getYearOfManufacture());
        if(request.getRegistrationDate() != null) aircraft.setRegistrationDate(request.getRegistrationDate());
        if(request.getNextMaintenanceDate() != null) aircraft.setNextMaintenanceDate(request.getNextMaintenanceDate());
        if(request.getOperatingAirlineId() != null) aircraft.setOperatingAirlineId(request.getOperatingAirlineId());
        if(request.getCurrentAirportId() != null) aircraft.setCurrentAirportId(request.getCurrentAirportId());
    }
}
