package pl.wsb.kino.reservation.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pl.wsb.kino.reservation.entity.ReservationStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationStatusRequestDTO {

    @NotNull(message = "Status rezerwacji jest wymagany")
    private ReservationStatus status;
}
