package pl.wsb.rules.examples.cafe.booking.dto;

import pl.wsb.rules.examples.cafe.booking.repository.TableLoad;

import java.math.BigDecimal;

/** DTO wiersza raportu „obciążenie stolików” (pytanie P3 z LAB 04). */
public class TableLoadResponse {

    private final Integer table;
    private final long reservations;
    private final BigDecimal deposits;

    public TableLoadResponse(Integer table, long reservations, BigDecimal deposits) {
        this.table = table;
        this.reservations = reservations;
        this.deposits = deposits;
    }

    public static TableLoadResponse from(TableLoad row) {
        return new TableLoadResponse(row.getTableNumber(), row.getReservations(), row.getDeposits());
    }

    public Integer getTable() {
        return table;
    }

    public long getReservations() {
        return reservations;
    }

    public BigDecimal getDeposits() {
        return deposits;
    }
}
