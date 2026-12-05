package pl.wsb.systemobslugiautomyjni.usage.repository;

import java.math.BigDecimal;

public interface ProductUsage {
    String getProductName();
    long getUsages();
    BigDecimal getTotalUsed();
}