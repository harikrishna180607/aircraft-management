package com.project6.baggage.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "baggage")
public class Baggage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long flightId;

    private Integer totalBags;

    private Integer loadedBags;

    private String status;

    public Baggage() {
    }

    public Baggage(Long id, Long flightId, Integer totalBags, Integer loadedBags, String status) {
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