package pl.wsb.systemobslugiautomyjni.usage.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** DTO żądania PUT: nowe dane całego zużycia. Bez id, bo id jest w ścieżce. */
public class ChangeUsageRequestDTO {

    @NotNull
    private Long productId;

    @NotNull
    @Positive
    private BigDecimal quantityUsed;

    @NotNull
    @PastOrPresent
    private LocalDateTime usedAt;

    // Jackson potrzebuje konstruktora bez parametrów i setterów
    public ChangeUsageRequestDTO() {
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public BigDecimal getQuantityUsed() {
        return quantityUsed;
    }

    public void setQuantityUsed(BigDecimal quantityUsed) {
        this.quantityUsed = quantityUsed;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }

    public void setUsedAt(LocalDateTime usedAt) {
        this.usedAt = usedAt;
    }
}
