package pl.wsb.kino.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pl.wsb.kino.payment.entity.PaymentMethod;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentSummaryDTO {

    private PaymentMethod method;
    private Long paymentCount;
    private BigDecimal totalAmount;
}
