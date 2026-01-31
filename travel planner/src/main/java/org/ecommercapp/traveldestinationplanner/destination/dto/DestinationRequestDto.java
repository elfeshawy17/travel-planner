package org.ecommercapp.traveldestinationplanner.destination.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DestinationRequestDto {
    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "Capital is required")
    private String capital;

    @NotBlank(message = "Region is required")
    private String region;

    @Min(0)
    private Long population;

    @NotBlank(message = "Currency is required")
    private String currency;

    @NotBlank(message = "Flag URL is required")
    private String flag;
}