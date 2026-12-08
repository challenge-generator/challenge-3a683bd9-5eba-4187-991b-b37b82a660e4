package com.bancoseguro.infrastructure.adapters.outbound;

import com.bancoseguro.core.domain.model.Vulnerability;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class SnykClient {
    private final RestTemplate restTemplate;
    private final String apiUrl;
    private final String apiToken;

    public SnykClient(RestTemplate restTemplate, String apiUrl, String apiToken) {
        this.restTemplate = Objects.requireNonNull(restTemplate, "RestTemplate cannot be null");
        this.apiUrl = Objects.requireNonNull(apiUrl, "API URL cannot be null");
        this.apiToken = Objects.requireNonNull(apiToken, "API token cannot be null");
        if (apiUrl.isBlank() || apiToken.isBlank()) {
            throw new IllegalArgumentException("API URL and token cannot be blank");
        }
    }

    public List<Vulnerability> scanProject(String projectId) {
        String url = UriComponentsBuilder.fromHttpUrl(apiUrl)
                .pathSegment("v1")
                .pathSegment("org")
                .pathSegment("project")
                .pathSegment(projectId)
                .pathSegment("issues")
                .toUriString();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "token " + apiToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        ResponseEntity<SnykResponse> response = restTemplate.exchange(
                url, HttpMethod.GET, new HttpEntity<>(headers), SnykResponse.class);

        if (response.getStatusCode() != HttpStatus.OK || response.getBody() == null) {
            throw new RuntimeException("Failed to scan project: " + response.getStatusCode());
        }

        if (response.getBody().issues == null) {
            return Collections.emptyList();
        }

        return response.getBody().issues.stream()
                .map(issue -> new Vulnerability(
                        issue.id,
                        issue.title,
                        mapSeverity(issue.severity),
                        issue.moduleName,
                        issue.cwe,
                        issue.fixInfo.fixAvailable ? issue.fixInfo.fixTitle : "No fix available"))
                .collect(Collectors.toList());
    }

    private Vulnerability.VulnerabilitySeverity mapSeverity(String snykSeverity) {
        return switch (snykSeverity.toUpperCase()) {
            case "LOW" -> Vulnerability.VulnerabilitySeverity.LOW;
            case "MEDIUM" -> Vulnerability.VulnerabilitySeverity.MEDIUM;
            case "HIGH" -> Vulnerability.VulnerabilitySeverity.HIGH;
            case "CRITICAL" -> Vulnerability.VulnerabilitySeverity.CRITICAL;
            default -> throw new IllegalArgumentException("Unknown severity: " + snykSeverity);
        };
    }

    private static class SnykResponse {
        List<SnykIssue> issues;
    }

    private static class SnykIssue {
        String id;
        String title;
        String severity;
        String moduleName;
        String cwe;
        SnykFixInfo fixInfo;
    }

    private static class SnykFixInfo {
        boolean fixAvailable;
        String fixTitle;
    }
}