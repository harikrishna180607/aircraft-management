package com.project6.crew.Controller;

import com.project6.crew.dto.CrewDto;
import com.project6.crew.Service.CrewService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/crew")
public class CrewController {

    private final CrewService crewService;

    public CrewController(CrewService crewService) {
        this.crewService = crewService;
    }

    @PostMapping
    public CrewDto saveCrew(@Valid @RequestBody CrewDto crewDto) {

        return crewService.saveCrew(crewDto);
    }

    @GetMapping
    public List<CrewDto> getAllCrew() {

        return crewService.getAllCrew();
    }

    @GetMapping("/{id}")
    public CrewDto getCrewById(@PathVariable Long id) {

        return crewService.getCrewById(id);
    }

    @PutMapping("/{id}")
    public CrewDto updateCrew(@PathVariable Long id,
                              @Valid @RequestBody CrewDto crewDto) {

        return crewService.updateCrew(id, crewDto);
    }

    @DeleteMapping("/{id}")
    public String deleteCrew(@PathVariable Long id) {

        crewService.deleteCrew(id);

        return "Crew Deleted Successfully";
    }

    @PostMapping("/assign")
    public CrewDto assignCrew() {

        return crewService.assignCrew();
    }

}