package org.ecommercapp.traveldestinationplanner.destination.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DestinationResponseDto {
    private Long id;
    private String country;
    private String capital;
    private String region;
    private Long population;
    private String currency;
    private String flag;
}