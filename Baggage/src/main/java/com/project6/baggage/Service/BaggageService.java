package com.project6.baggage.Service;

import com.project6.baggage.dto.BaggageDto;

import java.util.List;

public interface BaggageService {

    BaggageDto createBaggage(BaggageDto baggageDto);

    List<BaggageDto> getAllBaggage();

    BaggageDto getBaggageById(Long id);

    BaggageDto updateBaggage(Long id, BaggageDto baggageDto);

    void deleteBaggage(Long id);

    BaggageDto completeBaggage(Long id);

}