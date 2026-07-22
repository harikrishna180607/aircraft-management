package com.project6.flight.Service;

import com.project6.flight.dto.FlightDto;

import java.util.List;

public interface FlightService {

    FlightDto saveFlight(FlightDto flightDto);

    List<FlightDto> getAllFlights();

    FlightDto getFlightById(Long id);

    FlightDto updateFlight(Long id, FlightDto flightDto);

    void deleteFlight(Long id);

}