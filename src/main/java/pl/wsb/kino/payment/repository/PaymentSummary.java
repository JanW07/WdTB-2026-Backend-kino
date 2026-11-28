package pl.wsb.kino.payment.repository;

import pl.wsb.kino.payment.entity.PaymentMethod;

import java.math.BigDecimal;

public record PaymentSummary(PaymentMethod method, Long paymentCount, BigDecimal totalAmount) {
}
