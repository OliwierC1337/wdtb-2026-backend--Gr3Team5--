package pl.wsb.rules.examples.facade.report.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.rules.examples.facade.report.application.ReportService;

/** Raport przez fasadę innego modułu: kontroler → serwis → interfejs fasady → implementacja → repozytorium. */
@RestController
public class ReportController {

    private final ReportService reports;

    public ReportController(ReportService reports) {
        this.reports = reports;
    }

    @GetMapping("/api/reports/status")
    public int statusCount() {
        return reports.statusSummary().size();
    }
}
