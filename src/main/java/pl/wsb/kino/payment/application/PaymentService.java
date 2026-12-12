package pl.wsb.kino.payment.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kino.payment.dto.PaymentSummaryDTO;
import pl.wsb.kino.payment.repository.PaymentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository payments;

    @Transactional(readOnly = true)
    public List<PaymentSummaryDTO> summarizeByMethod() {
        return payments.summarizeByMethod().stream()
                .map(s -> new PaymentSummaryDTO(s.method(), s.paymentCount(), s.totalAmount()))
                .toList();
    }
}
