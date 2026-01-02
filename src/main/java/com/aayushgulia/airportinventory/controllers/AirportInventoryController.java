package com.aayushgulia.airportinventory.controllers;

import com.aayushgulia.airportinventory.Entities.Aircraft;
import com.aayushgulia.airportinventory.services.AirportInventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("aayush/acinventory")
public class AirportInventoryController {
    private AirportInventoryService service;

    public AirportInventoryController(AirportInventoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<Aircraft> getAircraftInventory() {
        return service.getInventory();
    }

    @PostMapping
    public void addAircraftToInventory(@RequestBody Aircraft aircraft) {
        service.addAircraftToInventory(aircraft);
    }
}

/*
{
    "aircraftName": "Boeing 777 NG Trent",
    "aircraftRegistration": "VT-HPC",
    "aircraftManufacturer": "Boeing",
    "aircraftEndurance": "17 hrs",
    "aircraftWake": "Heavy"
}
 */