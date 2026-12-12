package pl.wsb.kino.reservation.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pl.wsb.kino.reservation.entity.ReservationStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDTO {

    private Long id;
    private ReservationStatus status;
    private LocalDateTime createdAt;
    private Long userId;
    private String userEmail;
    private Long screeningId;
}
