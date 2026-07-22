package com.project6.crew.dto;

import jakarta.validation.constraints.NotBlank;

public class CrewDto {

    private Long id;

    @NotBlank(message="Crew Name is required")
    private String crewName;

    @NotBlank(message="Specialization is required")
    private String specialization;

    @NotBlank(message="Availability is required")
    private String availability;

    public CrewDto() {
    }

    public CrewDto(Long id,
                   String crewName,
                   String specialization,
                   String availability) {

        this.id=id;
        this.crewName=crewName;
        this.specialization=specialization;
        this.availability=availability;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id=id;
    }

    public String getCrewName() {
        return crewName;
    }

    public void setCrewName(String crewName) {
        this.crewName=crewName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization=specialization;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability=availability;
    }
}