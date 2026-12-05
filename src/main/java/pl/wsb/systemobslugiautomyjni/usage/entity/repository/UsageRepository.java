package pl.wsb.systemobslugiautomyjni.usage.entity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.systemobslugiautomyjni.usage.entity.usage;

import java.util.List;

public interface UsageRepository extends JpaRepository<usage, Long> {

    // P3: dla każdego środka nazwa, liczba zużyć i łączna ilość, od największej ilości
    @Query("""
            select p.name as productName, count(u) as usages, sum(u.quantity_used) as totalUsed
            from usage u join u.product p
            group by p.name
            order by sum(u.quantity_used) desc
            """)
    List<ProductUsage> usageByProduct();
}