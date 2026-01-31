package org.ecommercapp.traveldestinationplanner.user.wishlist.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationResponseDto;
import org.ecommercapp.traveldestinationplanner.destination.entity.Destination;
import org.ecommercapp.traveldestinationplanner.destination.mapper.DestinationMapper;
import org.ecommercapp.traveldestinationplanner.destination.repo.DestinationRepo;
import org.ecommercapp.traveldestinationplanner.user.entity.User;
import org.ecommercapp.traveldestinationplanner.user.repo.UserRepo;
import org.ecommercapp.traveldestinationplanner.user.wishlist.service.WishlistService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {
    private final UserRepo userRepo;
    private final DestinationRepo destinationRepo;
    private final DestinationMapper destinationMapper;

    @Override
    @Transactional
    public void addToWishlist(Long userId, Long destinationId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User Not Found"));

        Destination destination = destinationRepo.findById(destinationId)
                .orElseThrow(() -> new EntityNotFoundException("Destination not found"));

        user.getDestinations().add(destination);
    }

    @Override
    @Transactional(readOnly = true)
    public Set<DestinationResponseDto> getUserWishlist(Long userId) {
        if (!userRepo.existsById(userId)) {
            throw new EntityNotFoundException("User Not Found");
        }

        List<Destination> wishlist = destinationRepo.findByUserId(userId);
        return destinationMapper.toResponseDtoSet(wishlist);
    }
}