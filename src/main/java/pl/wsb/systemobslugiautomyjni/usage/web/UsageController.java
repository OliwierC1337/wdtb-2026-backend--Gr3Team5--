package pl.wsb.systemobslugiautomyjni.usage.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.systemobslugiautomyjni.usage.application.UsageService;
import pl.wsb.systemobslugiautomyjni.usage.dto.ChangeUsageRequestDTO;
import pl.wsb.systemobslugiautomyjni.usage.dto.NewUsageRequestDTO;
import pl.wsb.systemobslugiautomyjni.usage.dto.ProductUsageReportDTO;
import pl.wsb.systemobslugiautomyjni.usage.dto.UsageResponseDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/usages")
public class UsageController {

    private final UsageService service;

    public UsageController(UsageService service) {
        this.service = service;
    }

    @GetMapping
    public List<UsageResponseDTO> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public UsageResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/search")
    public List<UsageResponseDTO> search(@RequestParam("product") String product) {
        return service.searchByProductName(product);
    }

    @GetMapping("/report")
    public List<ProductUsageReportDTO> report() {
        return service.usageReport();
    }

    @PostMapping
    public ResponseEntity<UsageResponseDTO> add(@Valid @RequestBody NewUsageRequestDTO request) {
        UsageResponseDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }

    @PutMapping("/{id}")
    public UsageResponseDTO change(@PathVariable Long id, @Valid @RequestBody ChangeUsageRequestDTO request) {
        return service.change(id, request);
    }
}