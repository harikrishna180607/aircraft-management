package com.project6.baggage.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.project6.baggage.dto.BaggageDto;
import com.project6.baggage.Service.BaggageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/baggage")
public class BaggageController {

    private final BaggageService baggageService;

    public BaggageController(BaggageService baggageService) {
        this.baggageService = baggageService;
    }

    @PostMapping("/load")
    public BaggageDto createBaggage(@Valid @RequestBody BaggageDto baggageDto) {
        return baggageService.createBaggage(baggageDto);
    }

    @GetMapping
    public List<BaggageDto> getAllBaggage() {
        return baggageService.getAllBaggage();
    }

    @GetMapping("/{id}")
    public BaggageDto getBaggageById(@PathVariable Long id) {
        return baggageService.getBaggageById(id);
    }

    @PutMapping("/{id}")
    public BaggageDto updateBaggage(@PathVariable Long id,
                                    @Valid @RequestBody BaggageDto baggageDto) {
        return baggageService.updateBaggage(id, baggageDto);
    }

    @DeleteMapping("/{id}")
    public String deleteBaggage(@PathVariable Long id) {
        baggageService.deleteBaggage(id);
        return "Baggage Deleted Successfully";
    }

    @PutMapping("/{id}/complete")
    public BaggageDto completeBaggage(@PathVariable Long id) {
        return baggageService.completeBaggage(id);
    }
}