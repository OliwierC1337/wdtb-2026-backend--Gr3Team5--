package pl.wsb.systemobslugiautomyjni.notifications.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.systemobslugiautomyjni.notifications.entity.notifications;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1notificationsRepositoryTest {

    @Autowired
    private notificationsRepository repository;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Jakie powiadomienia dotyczyły środka o podanej nazwie? Alfabetycznie według typu powiadomienia.")
    void p1NotificationsOfProduct() {
        List<notifications> found = repository.findByProduct_NameOrderByTypeAsc("Płyn do szyb");

        // 1 powiadomienie z data.sql (WARNING) + 2 z p1.sql (INFO, ALERT); powiadomienie szamponu odpada
        assertThat(found)
                .extracting(notifications::getType)
                .containsExactly("ALERT", "INFO", "WARNING");
        assertThat(found)
                .allMatch(n -> n.getProduct().getName().equals("Płyn do szyb"));
    }
}
