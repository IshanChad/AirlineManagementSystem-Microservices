package com.ishan.airline_core_services.controller;

import com.ishan.airline_core_services.service.AircraftService;
import com.ishan.payload.request.AircraftRequest;
import com.ishan.payload.response.AircraftResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aircrafts")
@RequiredArgsConstructor
public class AircraftController {

    private final AircraftService aircraftService;

    @PostMapping
    public ResponseEntity<AircraftResponse> createAircraft(
            @RequestBody @Validated AircraftRequest request,
            @RequestHeader("X-User-Id") Long ownerId) {
        AircraftResponse response = aircraftService.createAircraft(request, ownerId);
        return ResponseEntity.status(201).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AircraftResponse> getAircraftById(@PathVariable Long id) {
        AircraftResponse response = aircraftService.getAircraftById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    public ResponseEntity<List<AircraftResponse>> listAllAircrafts(
            @RequestHeader("X-User-Id") Long ownerId) {
        List<AircraftResponse> response = aircraftService.getAllAircraftsByOwnerId(ownerId);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AircraftResponse> updateAircraft(
            @PathVariable Long id,
            @RequestBody @Validated AircraftRequest request,
            @RequestHeader("X-User-Id") Long ownerId) {
        AircraftResponse response = aircraftService.updateAircraft(id, request, ownerId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAircraft(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long ownerId) {
        aircraftService.deleteAircraft(id, ownerId);
        return ResponseEntity.noContent().build();
    }
}
