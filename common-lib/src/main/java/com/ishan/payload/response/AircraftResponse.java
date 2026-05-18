package com.ishan.payload.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AircraftResponse {

    private Long id;
    private String aircraftCode;
    private String aircraftModel;
    private String aircraftManufacturer;
    private String status;
    private Integer capacity;
    private Integer economySeats;
    private Integer businessSeats;
    private Integer firstClassSeats;
    private Integer range;
    private Integer cruisingSpeed;
    private Integer yearOfManufacture;
    private LocalDate registrationDate;
    private LocalDate nextMaintenanceDate;
    private Long operatingAirlineId;
    private Long currentAirportId;
}
