package pl.wsb.kino.reservation.application;

public class ReservationNotFoundException extends RuntimeException {

    public ReservationNotFoundException(Long id) {
        super("Reservation not found for id: " + id);
    }
}
