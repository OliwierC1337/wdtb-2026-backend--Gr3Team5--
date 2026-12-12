package pl.wsb.rules.examples.cafe.booking.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO żądania POST z warunkami Bean Validation; @Valid w kontrolerze zwraca 400, zanim kod serwisu się wykona;
 * serwis odczytuje dane getterami i sam tworzy z nich encję.
 * Jackson tworzy obiekt konstruktorem bez argumentów i wypełnia pola setterami.
 */
public class NewReservationRequest {

    @NotNull
    private Long guestId;
    @NotNull
    private Long tableId;
    @NotNull
    @Future
    private LocalDateTime startsAt;
    @NotNull
    @Positive
    private Integer partySize;
    @NotNull
    @PositiveOrZero
    private BigDecimal deposit;

    // mapowanie DTO żądania → dane dla serwisu

    public Long getGuestId() {
        return guestId;
    }

    public void setGuestId(Long guestId) {
        this.guestId = guestId;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public LocalDateTime getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(LocalDateTime startsAt) {
        this.startsAt = startsAt;
    }

    public Integer getPartySize() {
        return partySize;
    }

    public void setPartySize(Integer partySize) {
        this.partySize = partySize;
    }

    public BigDecimal getDeposit() {
        return deposit;
    }

    public void setDeposit(BigDecimal deposit) {
        this.deposit = deposit;
    }
}
