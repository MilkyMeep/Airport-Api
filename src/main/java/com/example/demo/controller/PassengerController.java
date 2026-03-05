package com.example.demo.controller;

import com.example.demo.entity.Passenger;
import com.example.demo.repository.PassengerRepository;
import com.example.demo.repository.CityRepository;
import com.example.demo.repository.AircraftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {
    
    @Autowired
    private PassengerRepository passengerRepository;
    
    @Autowired
    private CityRepository cityRepository;
    
    @Autowired
    private AircraftRepository aircraftRepository;
    
    @GetMapping
    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Passenger> getPassengerById(@PathVariable Long id) {
        return passengerRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public Passenger createPassenger(@RequestBody Passenger passenger) {
        return passengerRepository.save(passenger);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Passenger> updatePassenger(@PathVariable Long id, @RequestBody Passenger passengerDetails) {
        return passengerRepository.findById(id)
                .map(passenger -> {
                    passenger.setFirstName(passengerDetails.getFirstName());
                    passenger.setLastName(passengerDetails.getLastName());
                    passenger.setPhoneNumber(passengerDetails.getPhoneNumber());
                    if (passengerDetails.getCity() != null) {
                        cityRepository.findById(passengerDetails.getCity().getId())
                                .ifPresent(passenger::setCity);
                    }
                    return ResponseEntity.ok(passengerRepository.save(passenger));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePassenger(@PathVariable Long id) {
        return passengerRepository.findById(id)
                .map(passenger -> {
                    passengerRepository.delete(passenger);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/{passengerId}/aircraft/{aircraftId}")
    public ResponseEntity<Passenger> addAircraftToPassenger(
            @PathVariable Long passengerId,
            @PathVariable Long aircraftId) {
        return passengerRepository.findById(passengerId)
                .map(passenger -> {
                    aircraftRepository.findById(aircraftId)
                            .ifPresent(aircraft -> passenger.getAircraft().add(aircraft));
                    return ResponseEntity.ok(passengerRepository.save(passenger));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}