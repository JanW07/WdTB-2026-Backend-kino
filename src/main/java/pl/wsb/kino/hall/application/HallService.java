package pl.wsb.kino.hall.application;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kino.hall.dto.HallRequestDTO;
import pl.wsb.kino.hall.dto.HallResponseDTO;
import pl.wsb.kino.hall.entity.Hall;
import pl.wsb.kino.hall.mapper.HallMapper;
import pl.wsb.kino.hall.repository.HallRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HallService {

    private final HallRepository halls;
    private final HallMapper mapper;

    @Transactional(readOnly = true)
    public List<HallResponseDTO> findAll() {
        return halls.findAll().stream().map(mapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public HallResponseDTO findById(Long id) {
        return mapper.toDTO(findHall(id));
    }

    @Transactional
    public HallResponseDTO create(HallRequestDTO request) {
        Hall saved = halls.save(mapper.toEntity(request));
        return mapper.toDTO(saved);
    }

    @Transactional
    public void delete(Long id) {
        halls.delete(findHall(id));
    }

    private Hall findHall(Long id) {
        return halls.findById(id).orElseThrow(() -> new HallNotFoundException(id));
    }
}
