package pl.wsb.systemobslugiautomyjni.usage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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

    // LAB 05 (osoba 3): zużycia środka, którego nazwa zawiera podany tekst, od najnowszych
    @Query("""
            select u
            from usage u join fetch u.product p
            where lower(p.name) like lower(concat('%', :name, '%'))
            order by u.used_at desc
            """)
    List<usage> searchByProductName(@Param("name") String name);
}
