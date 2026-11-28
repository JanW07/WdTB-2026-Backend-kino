
package pl.wsb.kino.account.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.kino.account.domain.UserAccount;
import pl.wsb.kino.reservation.entity.ReservationStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Sql("/sql/p2-user-accounts.sql")
class P2UserAccountRepositoryTest {

    @Autowired
    private UserAccountRepository users;

    @Test
    @DisplayName("P2 Którzy użytkownicy mają co najmniej jedną rezerwację CONFIRMED? Każdy użytkownik tylko raz")
    void p2ConfirmedUsersWithoutDuplicates() {
        List<UserAccount> found = users.findUsersWithReservationStatus(ReservationStatus.CONFIRMED);

        assertThat(found).extracting(UserAccount::getEmail)
                .containsExactlyInAnyOrder(
                        "jan.worozanski@student.merito.pl",
                        "p2.multiple@example.test"
                );
    }

    @Test
    @DisplayName("P2 Użytkownicy z rezerwacją PENDING, także mający rezerwacje o innych statusach")
    void p2PendingUsers() {
        List<UserAccount> found = users.findUsersWithReservationStatus(ReservationStatus.PENDING);

        assertThat(found).extracting(UserAccount::getEmail)
                .containsExactlyInAnyOrder(
                        "michal.zielinski@student.merito.pl",
                        "p2.multiple@example.test"
                );
    }

    @Test
    @DisplayName("P2 Użytkownicy z rezerwacją CANCELLED, bez kont z innymi statusami i bez rezerwacji")
    void p2CancelledUsers() {
        List<UserAccount> found = users.findUsersWithReservationStatus(ReservationStatus.CANCELLED);

        assertThat(found).extracting(UserAccount::getEmail)
                .containsExactly("dawid.laka@student.merito.pl");
    }
}
