package org.ecommercapp.traveldestinationplanner.destination.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationRequestDto;
import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationResponseDto;
import org.ecommercapp.traveldestinationplanner.destination.entity.Destination;
import org.ecommercapp.traveldestinationplanner.destination.mapper.DestinationMapper;
import org.ecommercapp.traveldestinationplanner.destination.repo.DestinationRepo;
import org.ecommercapp.traveldestinationplanner.destination.service.DestinationService;
import org.ecommercapp.traveldestinationplanner.shared.dto.CustomPageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DestinationServiceImpl implements DestinationService {
    private final DestinationRepo destinationRepo;
    private final DestinationMapper destinationMapper;

    @Override
    public DestinationResponseDto addDestination(DestinationRequestDto dto) {
        Destination destination = destinationMapper.toDestination(dto);
        Destination savedDestination = destinationRepo.save(destination);
        return destinationMapper.toResponseDto(savedDestination);
    }

    @Override
    @Transactional
    public List<DestinationResponseDto> bulkAddDestinations(List<DestinationRequestDto> dtos) {
        List<Destination> destinations = destinationMapper.toEntityList(dtos);
        List<Destination> savedDestinations = destinationRepo.saveAll(destinations);
        return destinationMapper.toResponseDtoList(savedDestinations);
    }

    @Override
    public void deleteDestination(Long id) {
        if (!destinationRepo.existsById(id)) {
            throw new EntityNotFoundException("Destination with ID " + id + " not found");
        }
        destinationRepo.deleteById(id);
    }

    @Override
    public CustomPageResponse<DestinationResponseDto> getAllDestinations(Pageable pageable) {
        Page<Destination> destinationPage = destinationRepo.findAll(pageable);

        List<DestinationResponseDto> dtos = destinationPage.getContent()
                .stream()
                .map(destinationMapper::toResponseDto)
                .toList();

        return CustomPageResponse.of(destinationPage, dtos);
    }

    @Override
    public CustomPageResponse<DestinationResponseDto> searchDestinations(String query, Pageable pageable) {
        Page<Destination> searchResult = destinationRepo.searchDestination(query, pageable);

        List<DestinationResponseDto> dtos = searchResult.getContent()
                .stream()
                .map(destinationMapper::toResponseDto)
                .toList();

        return CustomPageResponse.of(searchResult, dtos);
    }
}