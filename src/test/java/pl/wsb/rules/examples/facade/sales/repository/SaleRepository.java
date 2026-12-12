package pl.wsb.rules.examples.facade.sales.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.rules.examples.cafe.booking.entity.Reservation;

import java.util.List;

/** Repozytorium z zestawieniem GROUP BY (autotest R5.07: ścieżka przez fasadę modułu). */
public interface SaleRepository extends JpaRepository<Reservation, Long> {

    @Query("select r.status, count(r) from Reservation r group by r.status")
    List<Object[]> countByStatus();
}
