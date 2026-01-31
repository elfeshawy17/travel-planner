package org.ecommercapp.traveldestinationplanner.user.wishlist.controller;

import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationResponseDto;
import org.ecommercapp.traveldestinationplanner.shared.dto.ApiResponse;
import org.ecommercapp.traveldestinationplanner.shared.util.ResponseFactory;
import org.ecommercapp.traveldestinationplanner.user.entity.User;
import org.ecommercapp.traveldestinationplanner.user.wishlist.service.WishlistService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {
    private final WishlistService wishlistService;
    private final ResponseFactory responseFactory;

    @PostMapping("/{destinationId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> addToWishlist(
            @PathVariable Long destinationId,
            @AuthenticationPrincipal User user
    ) {
        wishlistService.addToWishlist(user.getId(), destinationId);
        return responseFactory.noContent();
    }

    @GetMapping()
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<Set<DestinationResponseDto>>> getWishlist(
            @AuthenticationPrincipal User user
    ) {
        return responseFactory.ok(wishlistService.getUserWishlist(user.getId()));
    }
}