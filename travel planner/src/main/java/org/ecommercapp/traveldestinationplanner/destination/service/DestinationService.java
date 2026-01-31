package org.ecommercapp.traveldestinationplanner.destination.service;

import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationRequestDto;
import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationResponseDto;
import org.ecommercapp.traveldestinationplanner.shared.dto.CustomPageResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface DestinationService {
    // Admin operations
    DestinationResponseDto addDestination(DestinationRequestDto dto);
    List<DestinationResponseDto> bulkAddDestinations(List<DestinationRequestDto> dtos);
    void deleteDestination(Long id);

    // User operations
    CustomPageResponse<DestinationResponseDto> getAllDestinations(Pageable pageable);
    CustomPageResponse<DestinationResponseDto> searchDestinations(String query, Pageable pageable);
}