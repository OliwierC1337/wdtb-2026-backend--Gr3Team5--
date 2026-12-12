package pl.wsb.rules.examples.facade.sales.api;

import java.util.List;

/** Publiczny interfejs modułu sprzedaży: inne moduły nie znają jego repozytoriów. */
public interface SalesFacade {

    List<Object[]> statusSummary();
}
