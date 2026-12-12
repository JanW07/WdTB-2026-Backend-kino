package pl.wsb.kino.reservation.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kino.reservation.dto.ReservationResponseDTO;
import pl.wsb.kino.reservation.entity.Reservation;
import pl.wsb.kino.reservation.entity.ReservationStatus;
import pl.wsb.kino.reservation.mapper.ReservationMapper;
import pl.wsb.kino.reservation.repository.ReservationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservations;
    private final ReservationMapper mapper;

    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findAll() {
        return reservations.findAll().stream().map(mapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public ReservationResponseDTO findById(Long id) {
        return reservations.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new ReservationNotFoundException(id));
    }

    @Transactional
    public ReservationResponseDTO updateStatus(Long id, ReservationStatus status) {
        Reservation reservation = reservations.findById(id)
                .orElseThrow(() -> new ReservationNotFoundException(id));
        reservation.setStatus(status);
        return mapper.toDTO(reservations.save(reservation));
    }
}
