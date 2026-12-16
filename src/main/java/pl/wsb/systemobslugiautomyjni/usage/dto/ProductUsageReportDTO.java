package pl.wsb.systemobslugiautomyjni.usage.dto;

import pl.wsb.systemobslugiautomyjni.usage.repository.ProductUsage;

import java.math.BigDecimal;

public class ProductUsageReportDTO {

    private final String productName;
    private final long usages;
    private final BigDecimal totalUsed;

    public ProductUsageReportDTO(String productName, long usages, BigDecimal totalUsed) {
        this.productName = productName;
        this.usages = usages;
        this.totalUsed = totalUsed;
    }

    public static ProductUsageReportDTO from(ProductUsage row) {
        return new ProductUsageReportDTO(row.getProductName(), row.getUsages(), row.getTotalUsed());
    }

    public String getProductName() {
        return productName;
    }

    public long getUsages() {
        return usages;
    }

    public BigDecimal getTotalUsed() {
        return totalUsed;
    }
}
