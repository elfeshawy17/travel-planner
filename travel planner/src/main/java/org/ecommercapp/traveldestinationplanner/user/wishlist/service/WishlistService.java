package org.ecommercapp.traveldestinationplanner.user.wishlist.service;

import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationResponseDto;

import java.util.Set;

public interface WishlistService {
    void addToWishlist(Long userId, Long destinationId);
    Set<DestinationResponseDto> getUserWishlist(Long userId);
}