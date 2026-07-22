package com.project6.fuel.Controller;

import com.project6.fuel.dto.FuelDto;
import com.project6.fuel.Service.FuelService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fuel")
public class FuelController {

    private final FuelService fuelService;

    public FuelController(FuelService fuelService) {
        this.fuelService = fuelService;
    }

    @PostMapping("/request")
    public FuelDto createFuelRequest(@Valid @RequestBody FuelDto fuelDto) {

        return fuelService.createFuelRequest(fuelDto);
    }

    @GetMapping
    public List<FuelDto> getAllFuelRequests() {

        return fuelService.getAllFuelRequests();
    }

    @GetMapping("/{id}")
    public FuelDto getFuelRequestById(@PathVariable Long id) {

        return fuelService.getFuelRequestById(id);
    }

    @PutMapping("/{id}")
    public FuelDto updateFuelRequest(@PathVariable Long id,
                                     @Valid @RequestBody FuelDto fuelDto) {

        return fuelService.updateFuelRequest(id, fuelDto);
    }

    @DeleteMapping("/{id}")
    public String deleteFuelRequest(@PathVariable Long id) {

        fuelService.deleteFuelRequest(id);

        return "Fuel Request Deleted Successfully";
    }

    @PutMapping("/{id}/complete")
    public FuelDto completeFuelRequest(@PathVariable Long id) {

        return fuelService.completeFuelRequest(id);
    }

}