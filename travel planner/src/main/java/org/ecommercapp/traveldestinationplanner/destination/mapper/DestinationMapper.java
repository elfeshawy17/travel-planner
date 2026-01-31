package org.ecommercapp.traveldestinationplanner.destination.mapper;

import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationRequestDto;
import org.ecommercapp.traveldestinationplanner.destination.dto.DestinationResponseDto;
import org.ecommercapp.traveldestinationplanner.destination.entity.Destination;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface DestinationMapper {
    @Mapping(target = "id" , ignore = true)
    @Mapping(target = "users", ignore = true)
    Destination toDestination(DestinationRequestDto dto);

    DestinationResponseDto toResponseDto(Destination destination);

    List<Destination> toEntityList(List<DestinationRequestDto> dtos);

    List<DestinationResponseDto> toResponseDtoList(List<Destination> destinations);

    Set<DestinationResponseDto> toResponseDtoSet(List<Destination> destinations);
}