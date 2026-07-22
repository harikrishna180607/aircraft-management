package com.project6.fuel.Service;

import com.project6.fuel.dto.FuelDto;

import java.util.List;

public interface FuelService {

    FuelDto createFuelRequest(FuelDto fuelDto);

    List<FuelDto> getAllFuelRequests();

    FuelDto getFuelRequestById(Long id);

    FuelDto updateFuelRequest(Long id, FuelDto fuelDto);

    void deleteFuelRequest(Long id);

    FuelDto completeFuelRequest(Long id);

}