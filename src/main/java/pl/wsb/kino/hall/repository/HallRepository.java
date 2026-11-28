package pl.wsb.kino.hall.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kino.hall.entity.Hall;

public interface HallRepository extends JpaRepository<Hall, Long> {
}
