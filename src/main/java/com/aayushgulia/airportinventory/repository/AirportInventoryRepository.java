package com.aayushgulia.airportinventory.repository;

import com.aayushgulia.airportinventory.Entities.Aircraft;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AirportInventoryRepository extends JpaRepository<Aircraft, Long> {
}
