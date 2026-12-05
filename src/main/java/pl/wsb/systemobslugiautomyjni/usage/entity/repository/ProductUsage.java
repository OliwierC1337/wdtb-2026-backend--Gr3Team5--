package pl.wsb.systemobslugiautomyjni.usage.entity.repository;

import java.math.BigDecimal;

public interface ProductUsage {
    String getProductName();
    long getUsages();
    BigDecimal getTotalUsed();
}