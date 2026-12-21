package pl.wsb.systemobslugiautomyjni.usage.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.systemobslugiautomyjni.products.entity.products;
import pl.wsb.systemobslugiautomyjni.products.repository.productsRepository;
import pl.wsb.systemobslugiautomyjni.usage.dto.ChangeUsageRequestDTO;
import pl.wsb.systemobslugiautomyjni.usage.dto.NewUsageRequestDTO;
import pl.wsb.systemobslugiautomyjni.usage.dto.ProductUsageReportDTO;
import pl.wsb.systemobslugiautomyjni.usage.dto.UsageResponseDTO;
import pl.wsb.systemobslugiautomyjni.usage.entity.usage;
import pl.wsb.systemobslugiautomyjni.usage.repository.UsageRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class UsageService {

    private final UsageRepository usages;
    private final productsRepository products;

    public UsageService(UsageRepository usages, productsRepository products) {
        this.usages = usages;
        this.products = products;
    }

    public List<UsageResponseDTO> all() {
        return usages.findAll().stream().map(UsageResponseDTO::from).toList();
    }

    public UsageResponseDTO byId(Long id) {
        return usages.findById(id).map(UsageResponseDTO::from)
                .orElseThrow(() -> new UsageNotFoundException(id));
    }

    public List<UsageResponseDTO> searchByProductName(String name) {
        return usages.searchByProductName(name).stream().map(UsageResponseDTO::from).toList();
    }

    public List<ProductUsageReportDTO> usageReport() {
        return usages.usageByProduct().stream().map(ProductUsageReportDTO::from).toList();
    }

    @Transactional
    public UsageResponseDTO add(NewUsageRequestDTO request) {
        products product = products.findById(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundException(request.getProductId()));
        usage saved = usages.save(new usage(null, product, product.getName(), request.getQuantityUsed(),
                product.getUnit(), request.getUsedAt()));
        return UsageResponseDTO.from(saved);
    }

    @Transactional
    public UsageResponseDTO change(Long id, ChangeUsageRequestDTO request) {
        usage u = usages.findById(id).orElseThrow(() -> new UsageNotFoundException(id));
        products product = products.findById(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundException(request.getProductId()));
        u.change(product, request.getQuantityUsed(), request.getUsedAt());
        return UsageResponseDTO.from(u);
    }
}