package pl.wsb.rules.examples.cafe.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.rules.examples.cafe.booking.dto.NewReservationRequest;
import pl.wsb.rules.examples.cafe.booking.dto.ReservationResponse;
import pl.wsb.rules.examples.cafe.booking.dto.TableLoadResponse;
import pl.wsb.rules.examples.cafe.booking.entity.Guest;
import pl.wsb.rules.examples.cafe.booking.entity.Reservation;
import pl.wsb.rules.examples.cafe.booking.repository.GuestRepository;
import pl.wsb.rules.examples.cafe.booking.repository.ReservationRepository;
import pl.wsb.rules.examples.cafe.seating.entity.CafeTable;
import pl.wsb.rules.examples.cafe.seating.repository.CafeTableRepository;

import java.util.List;

/**
 * Serwis (warstwa application): przypadki użycia rezerwacji. Kontroler woła tylko serwis, serwis woła repozytoria.
 * Serwis mapuje encje na DTO: do kontrolera oddaje tylko DTO, encje nie wychodzą poza serwis.
 * Zależności przez konstruktor (pola final, bez @Autowired). Domyślnie transakcje tylko do odczytu, zapis w metodzie z @Transactional.
 */
@Service
@Transactional(readOnly = true)
public class ReservationService {

    private final ReservationRepository reservations;
    private final GuestRepository guests;
    private final CafeTableRepository tables;

    public ReservationService(ReservationRepository reservations, GuestRepository guests, CafeTableRepository tables) {
        this.reservations = reservations;
        this.guests = guests;
        this.tables = tables;
    }

    public List<ReservationResponse> all() {
        return reservations.findAll().stream().map(ReservationResponse::from).toList();
    }

    public ReservationResponse byId(Long id) {
        return ReservationResponse.from(find(id));
    }

    // reguła biznesowa: liczba gości nie może przekroczyć liczby miejsc przy stoliku
    @Transactional
    public ReservationResponse book(NewReservationRequest request) {
        Guest guest = guests.findById(request.getGuestId())
                .orElseThrow(() -> new IllegalArgumentException("Gość " + request.getGuestId() + " nie istnieje"));
        CafeTable table = tables.findById(request.getTableId())
                .orElseThrow(() -> new IllegalArgumentException("Stolik " + request.getTableId() + " nie istnieje"));
        if (request.getPartySize() > table.getSeats()) {
            throw new TableTooSmallException(table.getNumber(), table.getSeats(), request.getPartySize());
        }
        Reservation saved = reservations.save(new Reservation(guest, table, request.getStartsAt(), request.getPartySize(), request.getDeposit()));
        return ReservationResponse.from(saved);
    }

    // pytanie inwestora P3 z LAB 04 wystawione jako raport
    public List<TableLoadResponse> tableLoad() {
        return reservations.tableLoad().stream().map(TableLoadResponse::from).toList();
    }

    // usunięcie rezerwacji; brak rezerwacji: ReservationNotFoundException (404)
    @Transactional
    public void cancel(Long id) {
        reservations.delete(find(id));
    }

    // pomocnicza: encja do użytku wewnątrz serwisu; brak rezerwacji: ReservationNotFoundException (404)
    private Reservation find(Long id) {
        return reservations.findById(id).orElseThrow(() -> new ReservationNotFoundException(id));
    }
}
