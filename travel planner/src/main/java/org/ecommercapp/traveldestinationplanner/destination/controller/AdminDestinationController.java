package org.ecommercapp.traveldestinationplanner.destination.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationRequestDto;
import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationResponseDto;
import org.ecommercapp.traveldestinationplanner.destination.service.DestinationService;
import org.ecommercapp.traveldestinationplanner.shared.dto.ApiResponse;
import org.ecommercapp.traveldestinationplanner.shared.util.ResponseFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/destinations")
@RequiredArgsConstructor
public class AdminDestinationController {
    private final DestinationService destinationService;
    private final ResponseFactory responseFactory;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<DestinationResponseDto>> addDestination(@Valid @RequestBody DestinationRequestDto dto) {
        return responseFactory.created(destinationService.addDestination(dto));
    }

    @PostMapping("/bulk")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<DestinationResponseDto>>> addDestination(@Valid @RequestBody List<DestinationRequestDto> dtos) {
        return responseFactory.created(destinationService.bulkAddDestinations(dtos));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteDestination(@PathVariable Long id) {
        destinationService.deleteDestination(id);
        return responseFactory.noContent();
    }
}