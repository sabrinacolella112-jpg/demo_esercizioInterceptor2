package com.example.demo_esercizioInterceptor2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/flights")

public class FlightController {
    @Autowired
    private FlightService flightService;

    @GetMapping("/provision")
    public String provision(){
        flightService.provisionFlights();
        return "50 voli generati";
    }

    @GetMapping("")
    public List<FlightEntity> getAllFlights(){
        return flightService.getAllFlights();
    }
}
