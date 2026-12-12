package pl.wsb.rules.examples.broken.shop;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Część celowo błędnego przykładu (LAB 05): kontroler poza pakietem web, wstrzykiwanie przez pole z @Autowired,
 * repozytorium wołane bezpośrednio z kontrolera, encja w odpowiedzi i w żądaniu POST (bez @Valid, bez 201),
 * obsługa błędu zwracająca zwykły tekst zamiast ProblemDetail.
 */
@RestController
public class OrderController {

    @Autowired
    private OrderRepository orders;

    @GetMapping("/api/orders")
    public List<Order> all() {
        return orders.findAll();
    }

    @PostMapping("/api/orders")
    public Order create(@RequestBody Order order) {
        return orders.save(order);
    }

    @ExceptionHandler(IllegalStateException.class)
    public String failed(IllegalStateException e) {
        return e.getMessage();
    }
}
