package org.ecommercapp.traveldestinationplanner.external.service.impl;

import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.external.dto.destination.ExternalCountryDto;
import org.ecommercapp.traveldestinationplanner.external.dto.FlatDestinationDto;
import org.ecommercapp.traveldestinationplanner.external.mapper.ExternalMapper;
import org.ecommercapp.traveldestinationplanner.external.service.ExternalService;
import org.ecommercapp.traveldestinationplanner.shared.dto.CustomPageResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExternalServiceImpl implements ExternalService {
    private final WebClient restCountriesClient;
    private final ExternalMapper externalMapper;

    @Override
    public @Nullable List<FlatDestinationDto> fetchAll() {
        return restCountriesClient.get()
                .uri(
                        uriBuilder -> uriBuilder
                        .path("/all")
                        .queryParam("fields", "name,capital,region,population,currencies,flags")
                        .build()
                )
                .retrieve()
                .bodyToFlux(ExternalCountryDto.class)
                .map(externalMapper::toFlatDto)
                .collectList()
                .block();
    }

    @Override
    public CustomPageResponse<FlatDestinationDto> fetchAllPaged(Pageable pageable) {
        List<FlatDestinationDto> allDestinations = fetchAll();

        int start = (int) pageable.getOffset();
        int end = Math.min((start + pageable.getPageSize()), allDestinations.size());

        List<FlatDestinationDto> pagedList = new ArrayList<>();
        if (start <= allDestinations.size()) {
            pagedList = allDestinations.subList(start, end);
        }

        Page<FlatDestinationDto> tempPage = new PageImpl<>(pagedList, pageable, allDestinations.size());

        return CustomPageResponse.of(tempPage, pagedList);
    }
}