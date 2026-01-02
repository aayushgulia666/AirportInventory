package com.aayushgulia.airportinventory.controllers;

import com.aayushgulia.airportinventory.Entities.Aerodrome;
import com.aayushgulia.airportinventory.services.AerodromeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("aayush/aerodrome")
public class AerodromeController {
    private AerodromeService service;

    public AerodromeController(AerodromeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Aerodrome> getAerodromes() {
        return service.getAerodromes();
    }

    @PostMapping
    public void addAerodrome(@RequestBody Aerodrome aerodrome) {
        service.addAerodrome(aerodrome);
    }
}

/*
{
    "aerodromeName": "Denpasar",
    "aerodromeIATA": "DPS",
    "aerodromeElevation": "89 meters",
    "runwayAvailable": 4,
    "aerodromeType": "Controlled",
    "isControlled": true,
    "isNavAidAvailable": true
}
 */
