package com.project6.fuel.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "fuel_request")
public class FuelRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long flightId;

    private Double quantity;

    private String status;

    public FuelRequest() {
    }

    public FuelRequest(Long id, Long flightId, Double quantity, String status) {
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