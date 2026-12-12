package pl.wsb.systemobslugiautomyjni.usage.dto;

import pl.wsb.systemobslugiautomyjni.usage.entity.usage;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** DTO odpowiedzi: jedno zużycie środka, bez relacji encji (zamiast obiektu products tylko jego id i nazwa). */
public class UsageResponseDTO {

    private final Long id;
    private final Long productId;
    private final String productName;
    private final BigDecimal quantityUsed;
    private final String unit;
    private final LocalDateTime usedAt;

    public UsageResponseDTO(Long id, Long productId, String productName, BigDecimal quantityUsed, String unit,
                            LocalDateTime usedAt) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.quantityUsed = quantityUsed;
        this.unit = unit;
        this.usedAt = usedAt;
    }

    // mapowanie encja → DTO w jednym miejscu; woła je serwis
    public static UsageResponseDTO from(usage u) {
        return new UsageResponseDTO(u.getId(), u.getProduct().getId(), u.getProduct_name(), u.getQuantity_used(),
                u.getUnit(), u.getUsed_at());
    }

    public Long getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getQuantityUsed() {
        return quantityUsed;
    }

    public String getUnit() {
        return unit;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }
}
