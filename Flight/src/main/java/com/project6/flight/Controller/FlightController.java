package com.project6.flight.Controller;

import com.project6.flight.dto.FlightDto;
import com.project6.flight.Service.FlightService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @PostMapping
    public FlightDto saveFlight(@Valid @RequestBody FlightDto flightDto) {

        return flightService.saveFlight(flightDto);
    }

    @GetMapping
    public List<FlightDto> getAllFlights() {

        return flightService.getAllFlights();
    }

    @GetMapping("/{id}")
    public FlightDto getFlightById(@PathVariable Long id) {

        return flightService.getFlightById(id);
    }

    @PutMapping("/{id}")
    public FlightDto updateFlight(@PathVariable Long id,
                                  @Valid @RequestBody FlightDto flightDto) {

        return flightService.updateFlight(id, flightDto);
    }

    @DeleteMapping("/{id}")
    public String deleteFlight(@PathVariable Long id) {

        flightService.deleteFlight(id);

        return "Flight Deleted Successfully";
    }
}