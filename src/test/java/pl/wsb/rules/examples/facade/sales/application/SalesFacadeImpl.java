package pl.wsb.rules.examples.facade.sales.application;

import org.springframework.stereotype.Service;
import pl.wsb.rules.examples.facade.sales.api.SalesFacade;
import pl.wsb.rules.examples.facade.sales.repository.SaleRepository;

import java.util.List;

@Service
public class SalesFacadeImpl implements SalesFacade {

    private final SaleRepository sales;

    public SalesFacadeImpl(SaleRepository sales) {
        this.sales = sales;
    }

    @Override
    public List<Object[]> statusSummary() {
        return sales.countByStatus();
    }
}
