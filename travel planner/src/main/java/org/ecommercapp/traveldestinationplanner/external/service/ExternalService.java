package org.ecommercapp.traveldestinationplanner.external.service;

import org.ecommercapp.traveldestinationplanner.external.dto.FlatDestinationDto;
import org.ecommercapp.traveldestinationplanner.shared.dto.CustomPageResponse;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ExternalService {
    List<FlatDestinationDto> fetchAll();
    CustomPageResponse<FlatDestinationDto> fetchAllPaged(Pageable pageable);
}