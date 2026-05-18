package com.ishan.payload.request;

import com.ishan.embeddable.Address;
import com.ishan.embeddable.GeoCode;
import lombok.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.ZoneId;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AirportRequest {

    @NotBlank(message="IATA code is mandatory")
    @Size(min=3, max=3, message="IATA code must be exactly 3 characters")
    private String iataCode;

    @NotBlank(message="Airport name is mandatory")
    private String name;

    private ZoneId timeZone;

    @Valid
    private Address address;

    @NotNull(message="City ID is mandatory")
    private Long cityId;

    @Valid
    private GeoCode geoCode;
}
