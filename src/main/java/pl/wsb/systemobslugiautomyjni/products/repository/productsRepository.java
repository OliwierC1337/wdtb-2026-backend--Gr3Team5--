package pl.wsb.systemobslugiautomyjni.products.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.systemobslugiautomyjni.products.entity.products;

import java.time.LocalDateTime;
import java.util.List;

public interface productsRepository extends JpaRepository<products, Long> {

    // P2: środki zużyte co najmniej raz w podanym okresie; każdy środek tylko raz
    @Query("""
            select distinct p
            from usage u join u.product p
            where u.used_at between :from and :to
            order by p.name
            """)
    List<products> usedBetween(@Param("from") LocalDateTime from, @Param("to") LocalDateTime to);
}
