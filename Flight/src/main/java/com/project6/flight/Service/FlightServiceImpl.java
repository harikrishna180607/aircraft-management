package com.project6.flight.Service;

import com.project6.flight.dto.FlightDto;
import com.project6.flight.Entity.Flight;
import com.project6.flight.Exception.FlightNotFoundException;
import com.project6.flight.Repository.FlightRepository;
import com.project6.flight.Service.FlightService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;

    public FlightServiceImpl(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public FlightDto saveFlight(FlightDto flightDto) {

        Flight flight = convertToEntity(flightDto);

        if (flight.getStatus() == null || flight.getStatus().isBlank()) {
            flight.setStatus("SCHEDULED");
        }

        Flight savedFlight = flightRepository.save(flight);

        return convertToDto(savedFlight);
    }

    @Override
    public List<FlightDto> getAllFlights() {

        return flightRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public FlightDto getFlightById(Long id) {

        Flight flight = flightRepository.findById(id)
                .orElseThrow(() ->
                        new FlightNotFoundException("Flight not found with id : " + id));

        return convertToDto(flight);
    }

    @Override
    public FlightDto updateFlight(Long id, FlightDto flightDto) {

        Flight existingFlight = flightRepository.findById(id)
                .orElseThrow(() ->
                        new FlightNotFoundException("Flight not found with id : " + id));

        existingFlight.setFlightNumber(flightDto.getFlightNumber());
        existingFlight.setAirline(flightDto.getAirline());
        existingFlight.setArrivalTime(flightDto.getArrivalTime());
        existingFlight.setDepartureTime(flightDto.getDepartureTime());
        existingFlight.setStatus(flightDto.getStatus());

        Flight updatedFlight = flightRepository.save(existingFlight);

        return convertToDto(updatedFlight);
    }

    @Override
    public void deleteFlight(Long id) {

        Flight flight = flightRepository.findById(id)
                .orElseThrow(() ->
                        new FlightNotFoundException("Flight not found with id : " + id));

        flightRepository.delete(flight);
    }

    // Convert Entity to DTO
    private FlightDto convertToDto(Flight flight) {

        FlightDto dto = new FlightDto();

        dto.setId(flight.getId());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setAirline(flight.getAirline());
        dto.setArrivalTime(flight.getArrivalTime());
        dto.setDepartureTime(flight.getDepartureTime());
        dto.setStatus(flight.getStatus());

        return dto;
    }

    // Convert DTO to Entity
    private Flight convertToEntity(FlightDto dto) {

        Flight flight = new Flight();

        flight.setId(dto.getId());
        flight.setFlightNumber(dto.getFlightNumber());
        flight.setAirline(dto.getAirline());
        flight.setArrivalTime(dto.getArrivalTime());
        flight.setDepartureTime(dto.getDepartureTime());
        flight.setStatus(dto.getStatus());

        return flight;
    }
}