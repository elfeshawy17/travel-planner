package org.ecommercapp.traveldestinationplanner.destination.controller;

import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationResponseDto;
import org.ecommercapp.traveldestinationplanner.destination.service.DestinationService;
import org.ecommercapp.traveldestinationplanner.shared.dto.ApiResponse;
import org.ecommercapp.traveldestinationplanner.shared.dto.CustomPageResponse;
import org.ecommercapp.traveldestinationplanner.shared.util.ResponseFactory;
import org.ecommercapp.traveldestinationplanner.user.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
@RequiredArgsConstructor
public class UserDestinationController {
    private final DestinationService destinationService;
    private final ResponseFactory responseFactory;

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<CustomPageResponse<DestinationResponseDto>>> getAllDestinations(
            @PageableDefault(size = 10, sort = "country") Pageable pageable
    ) {
        return responseFactory.ok(destinationService.getAllDestinations(pageable));
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<CustomPageResponse<DestinationResponseDto>>> search(
            @RequestParam("query") String query,
            @PageableDefault(size = 10, sort = "country") Pageable pageable
    ) {
        return responseFactory.ok(destinationService.searchDestinations(query, pageable));
    }
}