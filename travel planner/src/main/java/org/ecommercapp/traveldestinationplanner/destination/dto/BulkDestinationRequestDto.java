package org.ecommercapp.traveldestinationplanner.destination.dto;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BulkDestinationRequestDto {
    @Valid
    private List<DestinationRequestDto> destinations;
}