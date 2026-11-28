package pl.wsb.kino.screening.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.kino.screening.entity.Screening;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1ScreeningRepositoryTest {

    @Autowired
    private ScreeningRepository screenings;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Kiedy grany jest film o podanym tytule? Lista seansów od najwcześniejszego")
    void p1ScreeningsOfMovieOrderedByStartsAt() {
        List<Screening> found = screenings.findByMovie_TitleOrderByStartsAtAsc("Diuna: Część druga");

        assertThat(found).hasSize(3);
        assertThat(found).extracting(Screening::getStartsAt)
                .containsExactly(
                        LocalDateTime.of(2026, 11, 1, 15, 0),
                        LocalDateTime.of(2026, 11, 1, 18, 0),
                        LocalDateTime.of(2026, 11, 3, 19, 0)
                )
                .isSortedAccordingTo(Comparator.naturalOrder());
    }
}
