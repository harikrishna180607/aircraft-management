package com.project6.gate.Service;

import com.project6.gate.dto.GateDto;

import java.util.List;

public interface GateService {

    GateDto saveGate(GateDto gateDto);

    List<GateDto> getAllGates();

    GateDto getGateById(Long id);

    GateDto updateGate(Long id, GateDto gateDto);

    void deleteGate(Long id);

    GateDto allocateGate();

}