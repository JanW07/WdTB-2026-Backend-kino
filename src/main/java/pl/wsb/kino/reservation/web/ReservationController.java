package pl.wsb.kino.reservation.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.kino.reservation.application.ReservationService;
import pl.wsb.kino.reservation.dto.ReservationResponseDTO;
import pl.wsb.kino.reservation.dto.ReservationStatusRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService service;

    @GetMapping
    public List<ReservationResponseDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ReservationResponseDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PatchMapping("/{id}/status")
    public ReservationResponseDTO updateStatus(@PathVariable Long id,
                                               @Valid @RequestBody ReservationStatusRequestDTO request) {
        return service.updateStatus(id, request.getStatus());
    }
}
