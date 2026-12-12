package pl.wsb.rules.examples.cafe.booking.application;

/** Wyjątek domenowy: rezerwacja o podanym id nie istnieje. Kontroler zamienia go na odpowiedź 404 (patrz ApiErrors). */
public class ReservationNotFoundException extends RuntimeException {

    public ReservationNotFoundException(Long id) {
        super("Rezerwacja " + id + " nie istnieje");
    }
}
