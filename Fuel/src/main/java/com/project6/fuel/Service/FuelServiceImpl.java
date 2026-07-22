package com.project6.fuel.Service;

import com.project6.fuel.dto.FuelDto;
import com.project6.fuel.Entity.FuelRequest;
import com.project6.fuel.Exception.FuelRequestNotFoundException;
import com.project6.fuel.Repository.FuelRepository;
import com.project6.fuel.Service.FuelService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FuelServiceImpl implements FuelService {

    private final FuelRepository fuelRepository;

    public FuelServiceImpl(FuelRepository fuelRepository) {
        this.fuelRepository = fuelRepository;
    }

    @Override
    public FuelDto createFuelRequest(FuelDto fuelDto) {

        FuelRequest fuelRequest = convertToEntity(fuelDto);

        if (fuelRequest.getStatus() == null || fuelRequest.getStatus().isBlank()) {
            fuelRequest.setStatus("PENDING");
        }

        FuelRequest savedFuel = fuelRepository.save(fuelRequest);

        return convertToDto(savedFuel);
    }

    @Override
    public List<FuelDto> getAllFuelRequests() {

        return fuelRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public FuelDto getFuelRequestById(Long id) {

        FuelRequest fuelRequest = fuelRepository.findById(id)
                .orElseThrow(() ->
                        new FuelRequestNotFoundException("Fuel Request not found with id : " + id));

        return convertToDto(fuelRequest);
    }

    @Override
    public FuelDto updateFuelRequest(Long id, FuelDto fuelDto) {

        FuelRequest fuelRequest = fuelRepository.findById(id)
                .orElseThrow(() ->
                        new FuelRequestNotFoundException("Fuel Request not found with id : " + id));

        fuelRequest.setFlightId(fuelDto.getFlightId());
        fuelRequest.setQuantity(fuelDto.getQuantity());
        fuelRequest.setStatus(fuelDto.getStatus());

        FuelRequest updatedFuel = fuelRepository.save(fuelRequest);

        return convertToDto(updatedFuel);
    }

    @Override
    public void deleteFuelRequest(Long id) {

        FuelRequest fuelRequest = fuelRepository.findById(id)
                .orElseThrow(() ->
                        new FuelRequestNotFoundException("Fuel Request not found with id : " + id));

        fuelRepository.delete(fuelRequest);
    }

    @Override
    public FuelDto completeFuelRequest(Long id) {

        FuelRequest fuelRequest = fuelRepository.findById(id)
                .orElseThrow(() ->
                        new FuelRequestNotFoundException("Fuel Request not found with id : " + id));

        fuelRequest.setStatus("COMPLETE");

        FuelRequest completedFuel = fuelRepository.save(fuelRequest);

        return convertToDto(completedFuel);
    }

    private FuelDto convertToDto(FuelRequest fuelRequest) {

        FuelDto dto = new FuelDto();

        dto.setId(fuelRequest.getId());
        dto.setFlightId(fuelRequest.getFlightId());
        dto.setQuantity(fuelRequest.getQuantity());
        dto.setStatus(fuelRequest.getStatus());

        return dto;
    }

    private FuelRequest convertToEntity(FuelDto dto) {

        FuelRequest fuelRequest = new FuelRequest();

        fuelRequest.setId(dto.getId());
        fuelRequest.setFlightId(dto.getFlightId());
        fuelRequest.setQuantity(dto.getQuantity());
        fuelRequest.setStatus(dto.getStatus());

        return fuelRequest;
    }

}