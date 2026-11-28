package pl.wsb.kino.payment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.kino.payment.entity.Payment;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    @Query("select new pl.wsb.kino.payment.repository.PaymentSummary(p.method, count(p), sum(p.amount)) "
            + "from Payment p group by p.method order by sum(p.amount) desc")
    List<PaymentSummary> summarizeByMethod();
}
