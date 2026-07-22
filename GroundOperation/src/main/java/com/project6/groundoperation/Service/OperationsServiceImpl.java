package com.project6.groundoperation.Service;

import com.project6.groundoperation.dto.BaggageDto;
import com.project6.groundoperation.dto.CrewDto;
import com.project6.groundoperation.dto.FlightDto;
import com.project6.groundoperation.dto.FuelDto;
import com.project6.groundoperation.dto.GateDto;
import com.project6.groundoperation.dto.OperationsStatusDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OperationsServiceImpl implements OperationsService {

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public OperationsStatusDto getOperationStatus(Long flightId) {

        OperationsStatusDto status = new OperationsStatusDto();

        // Flight Service
        FlightDto flight = restTemplate.getForObject(
                "http://localhost:8081/flights/" + flightId,
                FlightDto.class);

        // Gate Service
        GateDto gate = restTemplate.getForObject(
                "http://localhost:8083/gates/flight/" + flightId,
                GateDto.class);

        // Crew Service
        CrewDto crew = restTemplate.getForObject(
                "http://localhost:8084/crew/flight/" + flightId,
                CrewDto.class);

        // Fuel Service
        FuelDto fuel = restTemplate.getForObject(
                "http://localhost:8085/fuel/flight/" + flightId,
                FuelDto.class);

        // Baggage Service
        BaggageDto baggage = restTemplate.getForObject(
                "http://localhost:8090/baggage/flight/" + flightId,
                BaggageDto.class);

        status.setFlight(flight);
        status.setGate(gate);
        status.setCrew(crew);
        status.setFuel(fuel);
        status.setBaggage(baggage);

        if (fuel != null
                && baggage != null
                && "COMPLETE".equalsIgnoreCase(fuel.getStatus())
                && "COMPLETE".equalsIgnoreCase(baggage.getStatus())) {

            status.setDepartureStatus("READY");

        } else {

            status.setDepartureStatus("NOT READY");

        }

        return status;
    }

}