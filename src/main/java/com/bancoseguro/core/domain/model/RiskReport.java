package com.bancoseguro.core.domain.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public record RiskReport(
    String id,
    LocalDateTime creationDate,
    List<Risk> risks,
    String evaluator,
    String status) {

    public RiskReport {
        Objects.requireNonNull(id, "Report ID cannot be null");
        Objects.requireNonNull(creationDate, "Creation date cannot be null");
        Objects.requireNonNull(risks, "Risks list cannot be null");
        Objects.requireNonNull(evaluator, "Evaluator cannot be null");
        Objects.requireNonNull(status, "Status cannot be null");
        if (evaluator.isBlank() || status.isBlank()) {
            throw new IllegalArgumentException("Evaluator and status cannot be blank");
        }
    }

    public int getCriticalRisksCount() {
        return (int) risks.stream()
                .filter(Risk::isCritical)
                .count();
    }

    public boolean hasCriticalRisks() {
        return getCriticalRisksCount() > 0;
    }

    public String generateSummary() {
        return String.format("Risk Report [%s] - %d risks (%d critical)",
                id, risks.size(), getCriticalRisksCount());
    }
}