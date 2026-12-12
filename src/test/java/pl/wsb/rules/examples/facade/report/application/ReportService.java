package pl.wsb.rules.examples.facade.report.application;

import org.springframework.stereotype.Service;
import pl.wsb.rules.examples.facade.sales.api.SalesFacade;

import java.util.List;

@Service
public class ReportService {

    private final SalesFacade sales;

    public ReportService(SalesFacade sales) {
        this.sales = sales;
    }

    public List<Object[]> statusSummary() {
        return sales.statusSummary();
    }
}
