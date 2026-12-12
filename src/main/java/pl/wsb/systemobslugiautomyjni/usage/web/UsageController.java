package pl.wsb.systemobslugiautomyjni.usage.web;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.systemobslugiautomyjni.usage.application.UsageService;
import pl.wsb.systemobslugiautomyjni.usage.dto.UsageResponseDTO;

import java.util.List;

// importy: Oliwier

// importy: Patryk

// importy: Tomasz

/** Kontroler REST zużyć środków: odbiera żądanie, woła serwis, zwraca DTO. Bez decyzji i bez repozytorium. */
@RestController
@RequestMapping("/api/usages")
public class UsageController {

    private final UsageService service;

    public UsageController(UsageService service) {
        this.service = service;
    }

    // ===== Oliwier: GET /api/usages (ocena 3) + POST /api/usages (ocena 4) =====

    // ===== Patryk: GET /api/usages/{id} (ocena 3) + GET /api/usages/report (ocena 4) =====

    // ===== Tomasz: GET /api/usages/search (ocena 3) + PUT /api/usages/{id} (ocena 4) =====

}
