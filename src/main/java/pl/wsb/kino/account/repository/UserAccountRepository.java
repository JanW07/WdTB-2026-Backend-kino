package pl.wsb.kino.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.kino.account.domain.UserAccount;
import pl.wsb.kino.reservation.entity.ReservationStatus;

import java.util.List;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

    @Query("""
            select distinct u
            from Reservation r join r.user u
            where r.status = :status
            """)
    List<UserAccount> findUsersWithReservationStatus(@Param("status") ReservationStatus status);
}
