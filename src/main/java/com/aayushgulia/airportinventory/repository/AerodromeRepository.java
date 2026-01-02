package com.aayushgulia.airportinventory.repository;

import com.aayushgulia.airportinventory.Entities.Aerodrome;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AerodromeRepository extends JpaRepository<Aerodrome, Long> {
}
