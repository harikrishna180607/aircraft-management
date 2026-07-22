package com.project6.groundoperation.dto;

public class CrewDto {

    private Long id;
    private String crewName;
    private String specialization;
    private String availability;

    public CrewDto() {
    }

    public CrewDto(Long id, String crewName,
                   String specialization,
                   String availability) {
        this.id = id;
        this.crewName = crewName;
        this.specialization = specialization;
        this.availability = availability;
    }

    public Long getId() {
        return id;
    }

    public String getCrewName() {
        return crewName;
    }

    public void setCrewName(String crewName) {
        this.crewName = crewName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

}