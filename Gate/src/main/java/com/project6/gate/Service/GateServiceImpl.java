package com.project6.gate.Service;

import com.project6.gate.dto.GateDto;
import com.project6.gate.Entity.Gate;
import com.project6.gate.Exception.GateNotFoundException;
import com.project6.gate.Exception.GateUnavailableException;
import com.project6.gate.Repository.GateRepository;
import com.project6.gate.Service.GateService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GateServiceImpl implements GateService {

    private final GateRepository gateRepository;

    public GateServiceImpl(GateRepository gateRepository) {
        this.gateRepository = gateRepository;
    }

    @Override
    public GateDto saveGate(GateDto gateDto) {

        Gate gate = convertToEntity(gateDto);

        Gate savedGate = gateRepository.save(gate);

        return convertToDto(savedGate);
    }

    @Override
    public List<GateDto> getAllGates() {

        return gateRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public GateDto getGateById(Long id) {

        Gate gate = gateRepository.findById(id)
                .orElseThrow(() ->
                        new GateNotFoundException("Gate not found with id : " + id));

        return convertToDto(gate);
    }

    @Override
    public GateDto updateGate(Long id, GateDto gateDto) {

        Gate existingGate = gateRepository.findById(id)
                .orElseThrow(() ->
                        new GateNotFoundException("Gate not found with id : " + id));

        existingGate.setGateNumber(gateDto.getGateNumber());
        existingGate.setTerminal(gateDto.getTerminal());
        existingGate.setStatus(gateDto.getStatus());

        Gate updatedGate = gateRepository.save(existingGate);

        return convertToDto(updatedGate);
    }

    @Override
    public void deleteGate(Long id) {

        Gate gate = gateRepository.findById(id)
                .orElseThrow(() ->
                        new GateNotFoundException("Gate not found with id : " + id));

        gateRepository.delete(gate);
    }

    @Override
    public GateDto allocateGate() {

        Gate gate = gateRepository.findByStatus("AVAILABLE")
                .orElseThrow(() ->
                        new GateUnavailableException("No Gate Available"));

        gate.setStatus("BUSY");

        Gate updatedGate = gateRepository.save(gate);

        return convertToDto(updatedGate);
    }

    // Convert Entity to DTO
    private GateDto convertToDto(Gate gate) {

        GateDto dto = new GateDto();

        dto.setId(gate.getId());
        dto.setGateNumber(gate.getGateNumber());
        dto.setTerminal(gate.getTerminal());
        dto.setStatus(gate.getStatus());

        return dto;
    }

    // Convert DTO to Entity
    private Gate convertToEntity(GateDto dto) {

        Gate gate = new Gate();

        gate.setId(dto.getId());
        gate.setGateNumber(dto.getGateNumber());
        gate.setTerminal(dto.getTerminal());
        gate.setStatus(dto.getStatus());

        return gate;
    }
}