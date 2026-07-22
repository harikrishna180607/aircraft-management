package com.project6.groundoperation.dto;

public class BaggageDto {

    private Long id;
    private Long flightId;
    private Integer totalBags;
    private Integer loadedBags;
    private String status;

    public BaggageDto() {
    }

    public BaggageDto(Long id, Long flightId,
                      Integer totalBags,
                      Integer loadedBags,
                      String status) {
        this.id = id;
        this.flightId = flightId;
        this.totalBags = totalBags;
        this.loadedBags = loadedBags;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getFlightId() {
        return flightId;
    }

    public void setId(Long id) {
        this.id = id;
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