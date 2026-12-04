package pl.wsb.systemobslugiautomyjni.products.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.systemobslugiautomyjni.products.entity.products;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2productsRepositoryTest {

    @Autowired
    private productsRepository repository;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Które środki zostały co najmniej raz zużyte w podanym okresie? Każdy środek tylko raz.")
    void p2ProductsUsedInPeriod() {
        List<products> found = repository.usedBetween(
                LocalDateTime.of(2026, 10, 24, 8, 0),
                LocalDateTime.of(2026, 10, 24, 9, 30));

        // w okresie: szampon (08:30 z data.sql i 09:00 z p2.sql) oraz wosk (09:15);
        // płyn do szyb zużyto o 10:00 i 25.10, więc poza okresem
        assertThat(found)
                .extracting(products::getName)
                .containsExactly("Szampon samochodowy", "Wosk ochronny");
    }
}
