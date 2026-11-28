package pl.wsb.kino.screening.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kino.screening.entity.Screening;

import java.util.List;

public interface ScreeningRepository extends JpaRepository<Screening, Long> {

    List<Screening> findByMovie_TitleOrderByStartsAtAsc(String title);
}
