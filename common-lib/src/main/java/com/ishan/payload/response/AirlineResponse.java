package com.ishan.payload.response;

import com.ishan.enums.AirlineStatus;
import com.ishan.embeddable.Support;
import com.ishan.payload.dto.UserDTO;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AirlineResponse {
    private Long id;
    private String iataCode;
    private String icaoCode;
    private String name;
    private String alias;
    private String logoUrl;
    private String website;
    private String alliance;
    private AirlineStatus status;
    private Long headquartersCityId;
    private Support support;
    private Instant createdAt;
    private Instant updatedAt;
    private Long ownerId;
    private Long updatedById;
}
