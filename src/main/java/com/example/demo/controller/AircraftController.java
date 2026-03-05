package com.example.demo.controller;

import com.example.demo.entity.Aircraft;
import com.example.demo.repository.AircraftRepository;
import com.example.demo.repository.AirportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/aircraft")
public class AircraftController {
    
    @Autowired
    private AircraftRepository aircraftRepository;
    
    @Autowired
    private AirportRepository airportRepository;
    
    @GetMapping
    public List<Aircraft> getAllAircraft() {
        return aircraftRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Aircraft> getAircraftById(@PathVariable Long id) {
        return aircraftRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public Aircraft createAircraft(@RequestBody Aircraft aircraft) {
        return aircraftRepository.save(aircraft);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Aircraft> updateAircraft(@PathVariable Long id, @RequestBody Aircraft aircraftDetails) {
        return aircraftRepository.findById(id)
                .map(aircraft -> {
                    aircraft.setType(aircraftDetails.getType());
                    aircraft.setAirlineName(aircraftDetails.getAirlineName());
                    aircraft.setNumberOfPassengers(aircraftDetails.getNumberOfPassengers());
                    return ResponseEntity.ok(aircraftRepository.save(aircraft));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAircraft(@PathVariable Long id) {
        return aircraftRepository.findById(id)
                .map(aircraft -> {
                    aircraftRepository.delete(aircraft);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/{aircraftId}/airports/{airportId}")
    public ResponseEntity<Aircraft> addAirportToAircraft(
            @PathVariable Long aircraftId,
            @PathVariable Long airportId) {
        return aircraftRepository.findById(aircraftId)
                .map(aircraft -> {
                    airportRepository.findById(airportId)
                            .ifPresent(airport -> aircraft.getAirports().add(airport));
                    return ResponseEntity.ok(aircraftRepository.save(aircraft));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}