package pl.wsb.rules.examples.cafe.booking.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.rules.examples.cafe.booking.application.ReservationService;
import pl.wsb.rules.examples.cafe.booking.dto.NewReservationRequest;
import pl.wsb.rules.examples.cafe.booking.dto.ReservationResponse;
import pl.wsb.rules.examples.cafe.booking.dto.TableLoadResponse;

import java.net.URI;
import java.util.List;

/** Kontroler REST (warstwa web): HTTP ↔ DTO; logika i mapowanie w serwisie. Nie zna repozytoriów ani encji. */
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    // GET /api/reservations → 200 i lista
    @GetMapping
    public List<ReservationResponse> all() {
        return service.all();
    }

    // GET /api/reservations/7 → 200 albo 404 (ReservationNotFoundException obsługuje ApiErrors)
    @GetMapping("/{id}")
    public ReservationResponse byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // POST /api/reservations → 201 Created, nagłówek Location z adresem nowej rezerwacji; 400 przy błędach walidacji
    @PostMapping
    public ResponseEntity<ReservationResponse> book(@Valid @RequestBody NewReservationRequest request) {
        ReservationResponse saved = service.book(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    // DELETE /api/reservations/7 → 204 No Content albo 404
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        service.cancel(id);
        return ResponseEntity.noContent().build();
    }

    // GET /api/reservations/table-load → raport z pytania inwestora P3
    @GetMapping("/table-load")
    public List<TableLoadResponse> tableLoad() {
        return service.tableLoad();
    }
}
