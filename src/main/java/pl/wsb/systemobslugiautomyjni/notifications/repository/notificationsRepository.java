package pl.wsb.systemobslugiautomyjni.notifications.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.systemobslugiautomyjni.notifications.entity.notifications;

import java.util.List;

public interface notificationsRepository extends JpaRepository<notifications, Long> {

    // P1: powiadomienia dotyczące środka o podanej nazwie, alfabetycznie według typu
    List<notifications> findByProduct_NameOrderByTypeAsc(String name);
}
