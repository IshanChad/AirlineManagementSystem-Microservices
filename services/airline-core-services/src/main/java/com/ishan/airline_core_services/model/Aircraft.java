package com.ishan.airline_core_services.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.Instant;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import lombok.*;
import com.ishan.enums.AircraftStatus;

@Entity
@Table(name="aircrafts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder        
public class Aircraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false, length = 50)
    private String manufacturer;

    @Column(nullable = false)
    private Integer seatingCapacity;

    @Column(name = "economy_seats")
    private Integer economySeats = 0;

    @Column(name = "first_class_seats")
    private Integer firstClassSeats = 0;

    @Column(name = "business_seats")

    @Column(name = "premium_economy_seats")
    private Intege
     premiumE

    @Column(name   = "cruising_speed_kmh")  
    private Inte  cruisingSpeedKmh;

    @Column(name = "year_of_manufacture")
    private Integer yearOfManufacture;

    
    private LocalDate registrationDate;
  
    private LocalDate nextMaintainenceData;
    private Integer yearOfManufacture;
      

    @Column(nullable=false)

    
    @Column(name = "operating_airline_id",   nullable=false)  
    private Long   operatingAi

    @Column(name="aircraft_status", nullable=false, length=20)
    @Enumerated( E numType.STRING)  
    private AircraftStatus stat u s = AircraftStatus.ACTIVE;

    private Boolean isAvailable=true;

    @

     
    private Long currentAirportId;
     

    @Column(name="created_at", updatable=false, nullable=false)
    private Instant createdAt;
 
    @Column(name="updated_at", nullable=true)
    private Instant updatedAt;

    public Integer getTotalSeatingCapacity() {
        return economySeats + firstClassSeats + businessSeats + premiumEconomySeats;
    } 

    public boolean isOperational(){
        return AircraftStatus.ACTIVE.equals(this.status) && Boolean.TRUE.equals(isAvailable);
    } 
                  
                  ean requiresMaintenance(){
                  
}

