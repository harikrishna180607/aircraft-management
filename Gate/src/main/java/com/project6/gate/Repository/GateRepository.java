package com.project6.gate.Repository;

import com.project6.gate.Entity.Gate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GateRepository extends JpaRepository<Gate, Long> {

    Optional<Gate> findByStatus(String status);

}