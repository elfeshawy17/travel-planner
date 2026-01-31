package org.ecommercapp.traveldestinationplanner.external.dto.destination;

import java.util.List;
import java.util.Map;

public record ExternalCountryDto(
        NameDto name,
        List<String> capital,
        String region,
        Long population,
        Map<String, CurrencyDto> currencies,
        FlagsDto flags
) {}