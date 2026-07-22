package com.project6.baggage.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.project6.baggage.dto.BaggageDto;
import com.project6.baggage.Entity.Baggage;
import com.project6.baggage.Exception.BaggageException;
import com.project6.baggage.Repository.BaggageRepository;
import com.project6.baggage.Service.BaggageService;

@Service
public class BaggageServiceImpl implements BaggageService {

    private final BaggageRepository baggageRepository;

    public BaggageServiceImpl(BaggageRepository baggageRepository) {
        this.baggageRepository = baggageRepository;
    }

    @Override
    public BaggageDto createBaggage(BaggageDto baggageDto) {

        Baggage baggage = new Baggage();
        baggage.setFlightId(baggageDto.getFlightId());
        baggage.setTotalBags(baggageDto.getTotalBags());
        baggage.setLoadedBags(baggageDto.getLoadedBags());

        if (baggageDto.getStatus() == null || baggageDto.getStatus().isBlank()) {
            baggage.setStatus("PENDING");
        } else {
            baggage.setStatus(baggageDto.getStatus());
        }

        Baggage saved = baggageRepository.save(baggage);

        return convertToDto(saved);
    }

    @Override
    public List<BaggageDto> getAllBaggage() {

        return baggageRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public BaggageDto getBaggageById(Long id) {

        Baggage baggage = baggageRepository.findById(id)
                .orElseThrow(() -> new BaggageException("Baggage not found with id : " + id));

        return convertToDto(baggage);
    }

    @Override
    public BaggageDto updateBaggage(Long id, BaggageDto baggageDto) {

        Baggage baggage = baggageRepository.findById(id)
                .orElseThrow(() -> new BaggageException("Baggage not found with id : " + id));

        baggage.setFlightId(baggageDto.getFlightId());
        baggage.setTotalBags(baggageDto.getTotalBags());
        baggage.setLoadedBags(baggageDto.getLoadedBags());
        baggage.setStatus(baggageDto.getStatus());

        Baggage updated = baggageRepository.save(baggage);

        return convertToDto(updated);
    }

    @Override
    public void deleteBaggage(Long id) {

        Baggage baggage = baggageRepository.findById(id)
                .orElseThrow(() -> new BaggageException("Baggage not found with id : " + id));

        baggageRepository.delete(baggage);
    }

    @Override
    public BaggageDto completeBaggage(Long id) {

        Baggage baggage = baggageRepository.findById(id)
                .orElseThrow(() -> new BaggageException("Baggage not found with id : " + id));

        baggage.setStatus("COMPLETE");

        Baggage completed = baggageRepository.save(baggage);

        return convertToDto(completed);
    }

    private BaggageDto convertToDto(Baggage baggage) {

        BaggageDto dto = new BaggageDto();

        dto.setId(baggage.getId());
        dto.setFlightId(baggage.getFlightId());
        dto.setTotalBags(baggage.getTotalBags());
        dto.setLoadedBags(baggage.getLoadedBags());
        dto.setStatus(baggage.getStatus());

        return dto;
    }

    private Baggage convertToEntity(BaggageDto dto) {

        Baggage baggage = new Baggage();

        baggage.setFlightId(dto.getFlightId());
        baggage.setTotalBags(dto.getTotalBags());
        baggage.setLoadedBags(dto.getLoadedBags());
        baggage.setStatus(dto.getStatus());

        return baggage;
    }
}