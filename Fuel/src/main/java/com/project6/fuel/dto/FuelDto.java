package com.project6.fuel.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class FuelDto {

    private Long id;

    @NotNull(message = "Flight Id is required")
    private Long flightId;

    @Positive(message = "Fuel quantity must be greater than zero")
    private Double quantity;

    private String status;

    public FuelDto() {
    }

    public FuelDto(Long id, Long flightId, Double quantity, String status) {
        this.id = id;
        this.flightId = flightId;
        this.quantity = quantity;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public Double getQuantity() {
        return quantity;
    }

    public void setQuantity(Double quantity) {
        this.quantity = quantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}