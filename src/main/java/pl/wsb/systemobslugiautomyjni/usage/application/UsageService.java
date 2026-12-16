package pl.wsb.systemobslugiautomyjni.usage.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.systemobslugiautomyjni.products.entity.products;
import pl.wsb.systemobslugiautomyjni.products.repository.productsRepository;
import pl.wsb.systemobslugiautomyjni.usage.dto.UsageResponseDTO;
import pl.wsb.systemobslugiautomyjni.usage.entity.usage;
import pl.wsb.systemobslugiautomyjni.usage.repository.UsageRepository;
import java.util.List;
import pl.wsb.systemobslugiautomyjni.usage.dto.ProductUsageReportDTO;



@Service
@Transactional(readOnly = true)
public class UsageService {

    private final UsageRepository usages;
    private final productsRepository products;

    public UsageService(UsageRepository usages, productsRepository products) {
        this.usages = usages;
        this.products = products;
    }

    public UsageResponseDTO byId(Long id) {
        return usages.findById(id).map(UsageResponseDTO::from)
                .orElseThrow(() -> new UsageNotFoundException(id));
    }

    public List<ProductUsageReportDTO> usageReport() {
        return usages.usageByProduct().stream().map(ProductUsageReportDTO::from).toList();
    }

}
