package pl.wsb.systemobslugiautomyjni.usage.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.systemobslugiautomyjni.products.entity.products;
import pl.wsb.systemobslugiautomyjni.products.repository.productsRepository;
import pl.wsb.systemobslugiautomyjni.usage.dto.ChangeUsageRequestDTO;
import pl.wsb.systemobslugiautomyjni.usage.dto.UsageResponseDTO;
import pl.wsb.systemobslugiautomyjni.usage.entity.usage;
import pl.wsb.systemobslugiautomyjni.usage.repository.UsageRepository;

import java.util.List;



/** Serwis zużyć środków: tu są decyzje (szukanie, sprawdzanie, zapis); kontroler tylko go woła. */
@Service
@Transactional(readOnly = true)
public class UsageService {

    private final UsageRepository usages;
    private final productsRepository products;

    public UsageService(UsageRepository usages, productsRepository products) {
        this.usages = usages;
        this.products = products;
    }


    public List<UsageResponseDTO> searchByProductName(String name) {
        return usages.searchByProductName(name).stream().map(UsageResponseDTO::from).toList();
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
