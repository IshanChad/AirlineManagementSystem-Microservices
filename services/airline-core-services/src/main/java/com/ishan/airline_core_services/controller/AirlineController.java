package com.ishan.airline_core_services.controller;

import com.ishan.airline_core_services.service.AirlineService;
import com.ishan.enums.AirlineStatus;
import com.ishan.payload.request.AirlineRequest;
import com.ishan.payload.response.AirlineDropdownItem;
import com.ishan.payload.response.AirlineResponse;
import com.ishan.payload.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/airlines")
@RequiredArgsConstructor
public class AirlineController {
    
    private final AirlineService airlineService;
    
    @PostMapping
    public ResponseEntity<AirlineResponse> createAirline(
            @RequestBody @Valid AirlineRequest request,
            @RequestHeader("X-User-Id") Long userId) {
        return ResponseEntity.status(201).body(airlineService.createAirline(request, userId));
    }
    
    @GetMapping("/admin")
    public ResponseEntity<AirlineResponse> getAirlineByOwner(
            @RequestHeader("X-User-Id") Long ownerId) {
        return ResponseEntity.ok(airlineService.getAirlineByOwner(ownerId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AirlineResponse> getAirlineById(@PathVariable Long id) {
        return ResponseEntity.ok(airlineService.getAirlineById(id));
    }

    @GetMapping
    public ResponseEntity<Page<AirlineResponse>> getAllAirlines(Pageable pageable) {
        return ResponseEntity.ok(airlineService.getAllAirlines(pageable));
    }

    @PutMapping
    public ResponseEntity<AirlineResponse> updateAirline(
            @RequestBody @Valid AirlineRequest request,
            @RequestHeader("X-User-Id") Long userId) {
        return ResponseEntity.ok(airlineService.updateAirline(request, userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteAirline(
            @PathVariable Long id, 
            @RequestHeader("X-User-Id") Long userId) {
        airlineService.deleteAirline(id, userId);
        ApiResponse res = new ApiResponse("Airline deleted successfully");
        return ResponseEntity.ok(res);
    }

    @PatchMapping("/status/{airlineId}")
    public ResponseEntity<AirlineResponse> changeStatusByAdmin(
            @PathVariable Long airlineId, 
            @RequestParam AirlineStatus status) {
        return ResponseEntity.ok(airlineService.changeStausByAdmin(airlineId, status));
    }

    @GetMapping("/dropdown")
    public ResponseEntity<List<AirlineDropdownItem>> getAllAirlinesDropdown() {
        return ResponseEntity.ok(airlineService.getAllAirlinesDropdown());
    }
}
