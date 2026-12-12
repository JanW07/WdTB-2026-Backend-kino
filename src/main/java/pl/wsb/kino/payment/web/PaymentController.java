package pl.wsb.kino.payment.web;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.kino.payment.application.PaymentService;
import pl.wsb.kino.payment.dto.PaymentSummaryDTO;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService service;

    @GetMapping("/summary")
    public List<PaymentSummaryDTO> summarizeByMethod() {
        return service.summarizeByMethod();
    }
}
