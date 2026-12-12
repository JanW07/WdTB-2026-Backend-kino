package pl.wsb.kino.hall.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.wsb.kino.hall.dto.HallRequestDTO;
import pl.wsb.kino.hall.dto.HallResponseDTO;
import pl.wsb.kino.hall.entity.Hall;

@Mapper(componentModel = "spring")
public interface HallMapper {

    @Mapping(target = "rows", source = "layout.rows")
    @Mapping(target = "seatsPerRow", source = "layout.seatsPerRow")
    HallResponseDTO toDTO(Hall hall);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "screenings", ignore = true)
    @Mapping(target = "layout.rows", source = "rows")
    @Mapping(target = "layout.seatsPerRow", source = "seatsPerRow")
    Hall toEntity(HallRequestDTO requestDTO);
}
