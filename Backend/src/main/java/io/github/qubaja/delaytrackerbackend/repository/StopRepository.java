package io.github.qubaja.delaytrackerbackend.repository;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import io.github.qubaja.delaytrackerbackend.model.Stop;

public interface StopRepository extends JpaRepository<Stop, Integer> {

    Page<Stop> findByNameContainingIgnoreCase(String name,Pageable pageable);

    Optional<Stop> findByGtfsStopId(String gtfsStopId);
}