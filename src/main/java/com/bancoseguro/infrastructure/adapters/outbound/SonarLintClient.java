package com.bancoseguro.infrastructure.adapters.outbound;

import com.bancoseguro.core.domain.model.Vulnerability;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Component
public class SonarLintClient {

    private static final Logger logger = LoggerFactory.getLogger(SonarLintClient.class);

    private final RestTemplate restTemplate;
    private final String apiUrl;
    private final String apiToken;

    public SonarLintClient(RestTemplate restTemplate, String apiUrl, String apiToken) {
        this.restTemplate = restTemplate;
        this.apiUrl = apiUrl;
        this.apiToken = apiToken;
    }

    public List<Vulnerability> scanProject(String projectKey) {
        logger.info("Iniciando escaneo SonarLint para proyecto: {}", projectKey);

        try {
            String endpoint = buildEndpoint(projectKey);
            SonarLintResponse response = fetchAnalysisResults(endpoint);

            if (response == null || response.issues() == null) {
                logger.info("Escaneo SonarLint completado. No se encontraron issues.");
                return Collections.emptyList();
            }

            List<Vulnerability> vulnerabilities = response.issues().stream()
                    .map(this::mapIssueToVulnerability)
                    .toList();

            logger.info("Escaneo SonarLint completado. Se encontraron {} vulnerabilidades",
                    vulnerabilities.size());

            return vulnerabilities;

        } catch (Exception e) {
            logger.error("Error durante escaneo SonarLint: {}", e.getMessage(), e);
            return Collections.emptyList();
        }
    }

    private String buildEndpoint(String projectKey) {
        return String.format("%s/api/issues/search?componentKeys=%s&resolved=false",
                apiUrl, projectKey);
    }

    private SonarLintResponse fetchAnalysisResults(String endpoint) {
        try {
            return restTemplate.getForObject(endpoint, SonarLintResponse.class);
        } catch (Exception e) {
            logger.warn("No se pudieron obtener resultados de SonarLint: {}", e.getMessage());
            return null;
        }
    }

    private Vulnerability mapIssueToVulnerability(SonarLintIssue issue) {
        Vulnerability.VulnerabilitySeverity severity = mapSeverity(issue.severity());

        return new Vulnerability(
                generateVulnerabilityId(issue),
                issue.message(),
                severity,
                issue.component(),
                extractCweFromRule(issue.rule()),
                generateRemediation(issue)
        );
    }

    private String generateVulnerabilityId(SonarLintIssue issue) {
        return "SONAR-" + issue.key().substring(0, 8).toUpperCase();
    }

    private Vulnerability.VulnerabilitySeverity mapSeverity(String sonarSeverity) {
        if (sonarSeverity == null) {
            return Vulnerability.VulnerabilitySeverity.LOW;
        }

        return switch (sonarSeverity.toUpperCase()) {
            case "BLOCKER", "CRITICAL" -> Vulnerability.VulnerabilitySeverity.CRITICAL;
            case "MAJOR" -> Vulnerability.VulnerabilitySeverity.HIGH;
            case "MINOR" -> Vulnerability.VulnerabilitySeverity.LOW;
            default -> Vulnerability.VulnerabilitySeverity.MEDIUM;
        };
    }

    private String extractCweFromRule(String rule) {
        if (rule == null || rule.isBlank()) {
            return "N/A";
        }

        if (rule.contains("sql") || rule.contains("S3649")) {
            return "CWE-89";
        }
        if (rule.contains("xss") || rule.contains("S5247")) {
            return "CWE-79";
        }
        if (rule.contains("hardcoded") || rule.contains("S2068")) {
            return "CWE-798";
        }
        if (rule.contains("weak") || rule.contains("S4790")) {
            return "CWE-327";
        }

        return "CWE-" + rule.hashCode();
    }

    private String generateRemediation(SonarLintIssue issue) {
        if (issue == null || issue.rule() == null) {
            return "Revisar y corregir según guías de seguridad";
        }

        String rule = issue.rule().toLowerCase();
        if (rule.contains("sql")) {
            return "Usar consultas parametrizadas o prepared statements";
        }
        if (rule.contains("xss")) {
            return "Escapar correctamente la salida según el contexto";
        }
        if (rule.contains("hardcoded")) {
            return "Mover credenciales a configuración segura";
        }
        if (rule.contains("weak")) {
            return "Usar algoritmos criptográficos recomendados";
        }
        return "Seguir las recomendaciones del estándar de codificación segura";
    }

    private record SonarLintResponse(
            int total,
            List<SonarLintIssue> issues
    ) {}

    private record SonarLintIssue(
            String key,
            String rule,
            String severity,
            String message,
            String component,
            String line
    ) {}
}