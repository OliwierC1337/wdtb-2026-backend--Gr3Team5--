package pl.wsb.rules.examples.cafe.booking.application;

/** Wyjątek domenowy: złamana reguła biznesowa „liczba gości nie przekracza liczby miejsc przy stoliku”. Odpowiedź 409. */
public class TableTooSmallException extends RuntimeException {

    public TableTooSmallException(Integer tableNumber, int seats, int partySize) {
        super("Stolik " + tableNumber + " ma " + seats + " miejsc, a rezerwacja jest dla " + partySize + " osób");
    }
}
