package com.project6.crew.Service;

import com.project6.crew.dto.CrewDto;

import java.util.List;

public interface CrewService {

    CrewDto saveCrew(CrewDto crewDto);

    List<CrewDto> getAllCrew();

    CrewDto getCrewById(Long id);

    CrewDto updateCrew(Long id, CrewDto crewDto);

    void deleteCrew(Long id);

    CrewDto assignCrew();

}