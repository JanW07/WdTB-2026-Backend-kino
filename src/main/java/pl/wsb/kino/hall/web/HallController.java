package pl.wsb.kino.hall.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.kino.hall.application.HallService;
import pl.wsb.kino.hall.dto.HallRequestDTO;
import pl.wsb.kino.hall.dto.HallResponseDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/halls")
@RequiredArgsConstructor
public class HallController {

    private final HallService service;

    @GetMapping
    public List<HallResponseDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public HallResponseDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<HallResponseDTO> create(@Valid @RequestBody HallRequestDTO request) {
        HallResponseDTO created = service.create(request);
        return ResponseEntity.created(URI.create("/api/halls/" + created.getId())).body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
