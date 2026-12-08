package com.bancoseguro.core.domain.model;

import java.sql.*;
import java.util.*;

public class Risk {
    private final String id;
    private final String description;
    private final RiskLevel level;
    private final String mitigationMeasure;
    private final String affectedComponent;

    public enum RiskLevel {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public Risk(String id, String description, RiskLevel level, 
                String mitigationMeasure, String affectedComponent) {
        Objects.requireNonNull(id, "Risk ID cannot be null");
        Objects.requireNonNull(description, "Description cannot be null");
        Objects.requireNonNull(level, "Risk level cannot be null");
        Objects.requireNonNull(affectedComponent, "Affected component cannot be null");
        if (description.isBlank() || affectedComponent.isBlank()) {
            throw new IllegalArgumentException("Description and affected component cannot be blank");
        }
        this.id = id;
        this.description = description;
        this.level = level;
        this.mitigationMeasure = mitigationMeasure;
        this.affectedComponent = affectedComponent;
    }

    public String id() { return id; }
    public String description() { return description; }
    public RiskLevel level() { return level; }
    public String mitigationMeasure() { return mitigationMeasure; }
    public String affectedComponent() { return affectedComponent; }

    public boolean isCritical() {
        return level == RiskLevel.CRITICAL;
    }

    public String getFormattedRisk() {
        return String.format("[%s] %s (Affects: %s)", level, description, affectedComponent);
    }

    // Repository method demonstrating SQL injection prevention
    public static List<Risk> findByComponent(Connection conn, String componentFilter) throws SQLException {
        String sql = "SELECT id, description, level, mitigation_measure, affected_component FROM risks WHERE affected_component = ?";
        List<Risk> results = new ArrayList<>();
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, componentFilter);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    results.add(new Risk(
                        rs.getString("id"),
                        rs.getString("description"),
                        RiskLevel.valueOf(rs.getString("level")),
                        rs.getString("mitigation_measure"),
                        rs.getString("affected_component")
                    ));
                }
            }
        }
        return results;
    }

    public static List<Risk> findByLevel(Connection conn, RiskLevel levelFilter) throws SQLException {
        String sql = "SELECT id, description, level, mitigation_measure, affected_component FROM risks WHERE level = ?";
        List<Risk> results = new ArrayList<>();
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, levelFilter.name());
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    results.add(new Risk(
                        rs.getString("id"),
                        rs.getString("description"),
                        RiskLevel.valueOf(rs.getString("level")),
                        rs.getString("mitigation_measure"),
                        rs.getString("affected_component")
                    ));
                }
            }
        }
        return results;
    }
}