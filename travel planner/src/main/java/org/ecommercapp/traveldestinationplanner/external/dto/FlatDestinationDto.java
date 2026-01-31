package org.ecommercapp.traveldestinationplanner.external.dto;

public record FlatDestinationDto(
        String country,
        String capital,
        String region,
        Long population,
        String currency,
        String flag
) {
}