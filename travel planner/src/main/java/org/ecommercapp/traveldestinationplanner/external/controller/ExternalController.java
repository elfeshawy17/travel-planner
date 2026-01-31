package org.ecommercapp.traveldestinationplanner.external.controller;

import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.external.dto.FlatDestinationDto;
import org.ecommercapp.traveldestinationplanner.external.service.ExternalService;
import org.ecommercapp.traveldestinationplanner.shared.dto.ApiResponse;
import org.ecommercapp.traveldestinationplanner.shared.dto.CustomPageResponse;
import org.ecommercapp.traveldestinationplanner.shared.util.ResponseFactory;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/external-data")
@RequiredArgsConstructor
public class ExternalController {
    private final ExternalService externalService;
    private final ResponseFactory responseFactory;

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CustomPageResponse<FlatDestinationDto>>> getAll(Pageable pageable) {
        return responseFactory.ok(externalService.fetchAllPaged(pageable));
    }
}