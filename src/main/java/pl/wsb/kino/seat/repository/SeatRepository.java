package pl.wsb.kino.seat.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kino.seat.entity.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {
}
