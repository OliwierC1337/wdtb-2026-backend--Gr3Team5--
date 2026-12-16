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
import pl.wsb.systemobslugiautomyjni.usage.dto.ProductUsageReportDTO;


@RestController
@RequestMapping("/api/usages")
public class UsageController {

    private final UsageService service;

    public UsageController(UsageService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public UsageResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/report")
    public List<ProductUsageReportDTO> report() {
        return service.usageReport();
    }


}
