package com.aayushgulia.airportinventory.services;

import com.aayushgulia.airportinventory.Entities.Aerodrome;
import com.aayushgulia.airportinventory.repository.AerodromeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AerodromeService {
    private AerodromeRepository repository;

    public AerodromeService(AerodromeRepository repository) {
        this.repository = repository;
    }

    public List<Aerodrome> getAerodromes() {
        return repository.findAll();
    }

    public void addAerodrome(Aerodrome aerodrome) {
        repository.save(aerodrome);
    }
}
