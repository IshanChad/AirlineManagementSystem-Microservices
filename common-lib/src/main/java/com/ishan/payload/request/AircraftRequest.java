package com.ishan.payload.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AircraftRequest {

    @NotBlank(message = "Aircraft code is mandatory")
    private String aircraftCode;

    @NotBlank(message = "Aircraft model is mandatory")
    private String aircraftModel;

    @NotBlank(message = "Aircraft manufacturer is mandatory")
    private String aircraftManufacturer;

    @NotBlank(message = "Aircraft registration number is mandatory")
    private String registrationNumber;

    private String status;

    @NotNull(message = "Aircraft capacity is mandatory")
    @Positive(message = "Seating capacity must be positive")
    private Integer capacity;

    private Integer economySeats;

    private Integer businessSeats;

    private Integer firstClassSeats;

    @NotNull(message = "Aircraft range is mandatory")
    @Positive(message = "Aircraft range must be positive")
    private Integer range;

    @NotNull(message = "Aircraft cruising speed is mandatory")
    @Positive(message = "Aircraft cruising speed must be positive")
    private Integer cruisingSpeed;

    private Integer yearOfManufacture;

    private LocalDate registrationDate;

    private LocalDate nextMaintenanceDate;

    private Long operatingAirlineId;

    private Long currentAirportId;
}
