package com.aayushgulia.airportinventory.services;

import com.aayushgulia.airportinventory.Entities.Aircraft;
import com.aayushgulia.airportinventory.repository.AirportInventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AirportInventoryService {
    private final AirportInventoryRepository repository;

    public AirportInventoryService(AirportInventoryRepository repository) {
        this.repository = repository;
    }

    public List<Aircraft> getInventory() {
        return repository.findAll();
    }

    public void addAircraftToInventory(Aircraft aircraft) {
        repository.save(aircraft);
    }
}
