package com.project6.crew.Repository;

import com.project6.crew.Entity.Crew;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CrewRepository extends JpaRepository<Crew, Long> {

    Optional<Crew> findByAvailability(String availability);

}