package org.ecommercapp.traveldestinationplanner.external.mapper;

import org.ecommercapp.traveldestinationplanner.external.dto.destination.CurrencyDto;
import org.ecommercapp.traveldestinationplanner.external.dto.destination.ExternalCountryDto;
import org.ecommercapp.traveldestinationplanner.external.dto.FlatDestinationDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Map;

@Mapper(componentModel = "spring")
public interface ExternalMapper {
    @Mapping(target = "country", source = "name.common")
    @Mapping(target = "capital", expression = "java(mapCapital(dto.capital()))")
    @Mapping(target = "currency", expression = "java(mapCurrency(dto.currencies()))")
    @Mapping(target = "flag", source = "flags.png")
    FlatDestinationDto toFlatDto(ExternalCountryDto dto);

    default String mapCapital(List<String> capital) {
        if (capital == null || capital.isEmpty()) {
            return "N/A";
        }
        return capital.getFirst();
    }

    default String mapCurrency(Map<String, CurrencyDto> currencies) {
        if (currencies == null || currencies.isEmpty()) {
            return "N/A";
        }
        return currencies.values().iterator().next().name();
    }
}