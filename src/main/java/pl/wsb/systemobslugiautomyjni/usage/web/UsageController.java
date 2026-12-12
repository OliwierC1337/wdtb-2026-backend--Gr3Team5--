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

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.systemobslugiautomyjni.usage.dto.NewUsageRequestDTO;
import java.net.URI;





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


    @PostMapping
    public ResponseEntity<UsageResponseDTO> add(@Valid @RequestBody NewUsageRequestDTO request) {
        UsageResponseDTO saved = service.add(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
    }




}
