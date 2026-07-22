package com.project6.baggage.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class BaggageDto {

    private Long id;

    @NotNull(message = "Flight Id is required")
    private Long flightId;

    @Min(value = 0, message = "Total bags cannot be negative")
    private Integer totalBags;

    @Min(value = 0, message = "Loaded bags cannot be negative")
    private Integer loadedBags;

    private String status;

    public BaggageDto() {
    }

    public BaggageDto(Long id, Long flightId, Integer totalBags,
                      Integer loadedBags, String status) {
        this.id = id;
        this.flightId = flightId;
        this.totalBags = totalBags;
        this.loadedBags = loadedBags;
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

    public Integer getTotalBags() {
        return totalBags;
    }

    public void setTotalBags(Integer totalBags) {
        this.totalBags = totalBags;
    }

    public Integer getLoadedBags() {
        return loadedBags;
    }

    public void setLoadedBags(Integer loadedBags) {
        this.loadedBags = loadedBags;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}