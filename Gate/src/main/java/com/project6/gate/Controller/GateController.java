package com.project6.gate.Controller;

import com.project6.gate.dto.GateDto;
import com.project6.gate.Service.GateService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gates")
public class GateController {

    private final GateService gateService;

    public GateController(GateService gateService) {
        this.gateService = gateService;
    }

    // Create Gate
    @PostMapping
    public GateDto saveGate(@Valid @RequestBody GateDto gateDto) {

        return gateService.saveGate(gateDto);
    }

    // Get All Gates
    @GetMapping
    public List<GateDto> getAllGates() {

        return gateService.getAllGates();
    }

    // Get Gate By Id
    @GetMapping("/{id}")
    public GateDto getGateById(@PathVariable Long id) {

        return gateService.getGateById(id);
    }

    // Update Gate
    @PutMapping("/{id}")
    public GateDto updateGate(@PathVariable Long id,
                              @Valid @RequestBody GateDto gateDto) {

        return gateService.updateGate(id, gateDto);
    }

    // Delete Gate
    @DeleteMapping("/{id}")
    public String deleteGate(@PathVariable Long id) {

        gateService.deleteGate(id);

        return "Gate Deleted Successfully";
    }

    // Allocate Gate
    @PostMapping("/allocate")
    public GateDto allocateGate() {

        return gateService.allocateGate();
    }

}