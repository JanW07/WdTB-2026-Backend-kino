package pl.wsb.kino.reservation.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.wsb.kino.reservation.dto.ReservationResponseDTO;
import pl.wsb.kino.reservation.entity.Reservation;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userEmail", source = "user.email")
    @Mapping(target = "screeningId", source = "screening.id")
    ReservationResponseDTO toDTO(Reservation reservation);
}
