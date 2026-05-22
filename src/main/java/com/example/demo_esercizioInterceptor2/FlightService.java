package com.example.demo_esercizioInterceptor2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class FlightService {
    @Autowired
    private FlightRepository flightRepository;

    public void provisionFlights(){
        Random random = new Random();
        List<String> airports = new ArrayList<>();
        airports.add("FCO");
        airports.add("MXP");
        airports.add("NAP");
        airports.add("VCE");
        airports.add("LIN");
        airports.add("BGY");
        airports.add("BRI");

        for(int i = 0; i< 50 ; i++){
            FlightEntity flightEntity = new FlightEntity();
            flightEntity.setDescription("Flight" + random.ints(1000 + random.nextInt(9000)));
            flightEntity.setFromAirport(airports.get(random.nextInt(airports.size())));
            flightEntity.setToAirport(airports.get(random.nextInt(airports.size())));
            flightEntity.setStatus(FlightStatus.ONTIME);
            flightRepository.save(flightEntity);
        }
    }
    public List<FlightEntity> getAllFlights(){
        return flightRepository.findAll();
    }
}
