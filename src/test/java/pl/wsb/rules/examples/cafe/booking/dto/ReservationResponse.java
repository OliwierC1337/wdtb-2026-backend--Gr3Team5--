package pl.wsb.rules.examples.cafe.booking.dto;

import pl.wsb.rules.examples.cafe.booking.entity.Reservation;
import pl.wsb.rules.examples.cafe.booking.entity.ReservationStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** DTO odpowiedzi: tylko pola potrzebne klientowi API, bez relacji encji (nie ma pętli gość ↔ rezerwacje ani leniwego ładowania). */
public class ReservationResponse {

    private final Long id;
    private final String guest;
    private final Integer table;
    private final LocalDateTime startsAt;
    private final Integer partySize;
    private final ReservationStatus status;
    private final BigDecimal deposit;

    public ReservationResponse(Long id, String guest, Integer table, LocalDateTime startsAt, Integer partySize,
                               ReservationStatus status, BigDecimal deposit) {
        this.id = id;
        this.guest = guest;
        this.table = table;
        this.startsAt = startsAt;
        this.partySize = partySize;
        this.status = status;
        this.deposit = deposit;
    }

    // mapowanie encja → DTO w jednym miejscu; woła je serwis
    public static ReservationResponse from(Reservation r) {
        return new ReservationResponse(r.getId(), r.getGuest().getFullName(), r.getTable().getNumber(), r.getStartsAt(),
                r.getPartySize(), r.getStatus(), r.getDeposit());
    }

    // gettery: Jackson zamienia je na pola JSON (getGuest → "guest")
    public Long getId() {
        return id;
    }

    public String getGuest() {
        return guest;
    }

    public Integer getTable() {
        return table;
    }

    public LocalDateTime getStartsAt() {
        return startsAt;
    }

    public Integer getPartySize() {
        return partySize;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public BigDecimal getDeposit() {
        return deposit;
    }
}
