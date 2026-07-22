package com.project6.fuel.Repository;

import com.project6.fuel.Entity.FuelRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuelRepository extends JpaRepository<FuelRequest, Long> {

}