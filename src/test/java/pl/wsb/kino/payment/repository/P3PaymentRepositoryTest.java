package pl.wsb.kino.payment.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.kino.payment.entity.PaymentMethod;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3PaymentRepositoryTest {

    @Autowired
    private PaymentRepository payments;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Ile płatności i jaka łączna kwota przypada na każdą metodę płatności?")
    void paymentsGroupedByMethod() {
        List<PaymentSummary> result = payments.summarizeByMethod();

        assertThat(result).extracting(PaymentSummary::method)
                .containsExactly(PaymentMethod.CARD, PaymentMethod.BLIK, PaymentMethod.CASH);
        assertThat(result.get(0).paymentCount()).isEqualTo(2L);
        assertThat(result.get(0).totalAmount()).isEqualByComparingTo(new BigDecimal("66.00"));
    }
}
