package com.project6.groundoperation.dto;

public class OperationsStatusDto {

    private FlightDto flight;
    private GateDto gate;
    private CrewDto crew;
    private FuelDto fuel;
    private BaggageDto baggage;
    private String departureStatus;

    public OperationsStatusDto() {
    }

    public FlightDto getFlight() {
        return flight;
    }

    public void setFlight(FlightDto flight) {
        this.flight = flight;
    }

    public GateDto getGate() {
        return gate;
    }

    public void setGate(GateDto gate) {
        this.gate = gate;
    }

    public CrewDto getCrew() {
        return crew;
    }

    public void setCrew(CrewDto crew) {
        this.crew = crew;
    }

    public FuelDto getFuel() {
        return fuel;
    }

    public void setFuel(FuelDto fuel) {
        this.fuel = fuel;
    }

    public BaggageDto getBaggage() {
        return baggage;
    }

    public void setBaggage(BaggageDto baggage) {
        this.baggage = baggage;
    }

    public String getDepartureStatus() {
        return departureStatus;
    }

    public void setDepartureStatus(String departureStatus) {
        this.departureStatus = departureStatus;
    }

}