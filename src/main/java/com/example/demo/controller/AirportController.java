package com.example.demo.controller;

import com.example.demo.entity.Airport;
import com.example.demo.entity.City;
import com.example.demo.repository.AirportRepository;
import com.example.demo.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/airports")
public class AirportController {
    
    @Autowired
    private AirportRepository airportRepository;
    
    @Autowired
    private CityRepository cityRepository;
    
    @GetMapping
    public List<Airport> getAllAirports() {
        return airportRepository.findAll();
    }
    
    @PostMapping
    public Airport createAirport(@RequestBody Airport airport) {
        return airportRepository.save(airport);
    }
    
    @GetMapping("/by-city/{cityId}")
    public List<Airport> getAirportsByCity(@PathVariable Long cityId) {
        return airportRepository.findByCityId(cityId);
    }
}