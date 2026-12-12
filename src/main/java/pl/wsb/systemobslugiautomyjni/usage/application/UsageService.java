package pl.wsb.systemobslugiautomyjni.usage.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.systemobslugiautomyjni.products.entity.products;
import pl.wsb.systemobslugiautomyjni.products.repository.productsRepository;
import pl.wsb.systemobslugiautomyjni.usage.dto.UsageResponseDTO;
import pl.wsb.systemobslugiautomyjni.usage.entity.usage;
import pl.wsb.systemobslugiautomyjni.usage.repository.UsageRepository;

import java.util.List;

// importy: Oliwier

// importy: Patryk

// importy: Tomasz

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

    // ===== Oliwier: lista (ocena 3) + dodawanie (ocena 4) =====

    // ===== Patryk: jedno zużycie po id (ocena 3) + raport P3 (ocena 4) =====

    // ===== Tomasz: wyszukiwanie (ocena 3) + zmiana PUT (ocena 4) =====

}
