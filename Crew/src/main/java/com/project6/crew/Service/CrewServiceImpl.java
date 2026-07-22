package com.project6.crew.Service;

import com.project6.crew.dto.CrewDto;
import com.project6.crew.Entity.Crew;
import com.project6.crew.Exception.CrewNotFoundException;
import com.project6.crew.Exception.CrewUnavailableException;
import com.project6.crew.Repository.CrewRepository;
import com.project6.crew.Service.CrewService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CrewServiceImpl implements CrewService {

    private final CrewRepository crewRepository;

    public CrewServiceImpl(CrewRepository crewRepository) {
        this.crewRepository = crewRepository;
    }

    @Override
    public CrewDto saveCrew(CrewDto crewDto) {

        Crew crew = convertToEntity(crewDto);

        Crew savedCrew = crewRepository.save(crew);

        return convertToDto(savedCrew);
    }

    @Override
    public List<CrewDto> getAllCrew() {

        return crewRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public CrewDto getCrewById(Long id) {

        Crew crew = crewRepository.findById(id)
                .orElseThrow(() ->
                        new CrewNotFoundException("Crew not found with id : " + id));

        return convertToDto(crew);
    }

    @Override
    public CrewDto updateCrew(Long id, CrewDto crewDto) {

        Crew crew = crewRepository.findById(id)
                .orElseThrow(() ->
                        new CrewNotFoundException("Crew not found with id : " + id));

        crew.setCrewName(crewDto.getCrewName());
        crew.setSpecialization(crewDto.getSpecialization());
        crew.setAvailability(crewDto.getAvailability());

        Crew updatedCrew = crewRepository.save(crew);

        return convertToDto(updatedCrew);
    }

    @Override
    public void deleteCrew(Long id) {

        Crew crew = crewRepository.findById(id)
                .orElseThrow(() ->
                        new CrewNotFoundException("Crew not found with id : " + id));

        crewRepository.delete(crew);
    }

    @Override
    public CrewDto assignCrew() {

        Crew crew = crewRepository.findByAvailability("AVAILABLE")
                .orElseThrow(() ->
                        new CrewUnavailableException("No Crew Available"));

        crew.setAvailability("BUSY");

        Crew assignedCrew = crewRepository.save(crew);

        return convertToDto(assignedCrew);
    }

    // Convert Entity to DTO
    private CrewDto convertToDto(Crew crew) {

        CrewDto dto = new CrewDto();

        dto.setId(crew.getId());
        dto.setCrewName(crew.getCrewName());
        dto.setSpecialization(crew.getSpecialization());
        dto.setAvailability(crew.getAvailability());

        return dto;
    }

    // Convert DTO to Entity
    private Crew convertToEntity(CrewDto dto) {

        Crew crew = new Crew();

        crew.setId(dto.getId());
        crew.setCrewName(dto.getCrewName());
        crew.setSpecialization(dto.getSpecialization());
        crew.setAvailability(dto.getAvailability());

        return crew;
    }

}