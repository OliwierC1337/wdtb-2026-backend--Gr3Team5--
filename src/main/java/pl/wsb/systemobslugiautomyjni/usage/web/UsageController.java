package pl.wsb.systemobslugiautomyjni.usage.web;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import pl.wsb.systemobslugiautomyjni.usage.application.UsageService;
import pl.wsb.systemobslugiautomyjni.usage.dto.ChangeUsageRequestDTO;
import pl.wsb.systemobslugiautomyjni.usage.dto.UsageResponseDTO;

import java.util.List;



@RestController
@RequestMapping("/api/usages")
public class UsageController {

    private final UsageService service;

    public UsageController(UsageService service) {
        this.service = service;
    }



    @GetMapping("/search")
    public List<UsageResponseDTO> search(@RequestParam("product") String product) {
        return service.searchByProductName(product);
    }

    @PutMapping("/{id}")
    public UsageResponseDTO change(@PathVariable Long id, @Valid @RequestBody ChangeUsageRequestDTO request) {
        return service.change(id, request);
    }
}
