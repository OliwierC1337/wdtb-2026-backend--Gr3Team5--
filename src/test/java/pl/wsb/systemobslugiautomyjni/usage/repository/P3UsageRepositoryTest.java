package pl.wsb.systemobslugiautomyjni.usage.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.systemobslugiautomyjni.usage.entity.repository.ProductUsage;
import pl.wsb.systemobslugiautomyjni.usage.entity.repository.UsageRepository;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3UsageRepositoryTest {

    @Autowired
    private UsageRepository usageRepository;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Jak intensywnie zużywane są poszczególne środki? Nazwa środka, liczba zużyć i łączna zużyta ilość, od największej ilości")
    void p3UsageIntensity() {
        List<ProductUsage> report = usageRepository.usageByProduct();

        assertThat(report).hasSize(3);
        assertThat(report)
                .extracting(ProductUsage::getProductName)
                .containsExactly("Szampon samochodowy", "Płyn do szyb", "Wosk ochronny");

        assertThat(report.get(0).getUsages()).isEqualTo(2);
        assertThat(report.get(0).getTotalUsed()).isEqualByComparingTo("3.50");
        assertThat(report.get(1).getUsages()).isEqualTo(2);
        assertThat(report.get(1).getTotalUsed()).isEqualByComparingTo("1.50");
        assertThat(report.get(2).getUsages()).isEqualTo(1);
        assertThat(report.get(2).getTotalUsed()).isEqualByComparingTo("0.30");
    }
}