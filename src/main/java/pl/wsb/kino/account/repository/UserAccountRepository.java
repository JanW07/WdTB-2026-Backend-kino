package pl.wsb.kino.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kino.account.domain.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}
