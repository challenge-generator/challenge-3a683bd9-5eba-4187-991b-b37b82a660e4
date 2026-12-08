# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/com/bancoseguro/infrastructure/adapters/outbound/VulnerabilityScannerAdapter.java` — La pieza p2 (Integración con herramientas de escaneo de vulnerabilidades, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).

## Herramientas

- **Owasp ZAP**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Snyk**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **SonarLint**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Seguridad**: Tecnologia del perfil del candidato: el reto se resuelve con ella.

## Lo que le falta a este proyecto

Esto NO lo tenes que adivinar: salio de comparar el proyecto contra la arquitectura declarada del reto y de un analisis estatico del codigo. Completalo TODO.

### Boilerplate del stack que falta

Sin esto no compila ni arranca. Es andamiaje, no toca nada de lo pedagogico:

- **XSteps.java** — Sin los step definitions, los pasos Gherkin no tienen implementacion y Cucumber falla con "step undefined".

### Referencias colgando en el codigo que si esta

Cada una rompe la compilacion:

- `src/main/java/com/bancoseguro/core/domain/model/Risk.java` — `RiskLevel.name`: Se invoca `name` sobre `RiskLevel`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Calidad de Software, Especialidad Automatizador, Tecnología Seguridad, Advanced L2

### Brecha de conocimiento
Comprende conceptos relacionados con las pruebas de seguridad, como: evaluación de riesgos y su gestión, la identificación de vulnerabilidades, las técnicas de inyección SQL, la autenticación, la autorización y la criptografía aplicados en proyectos de manera efectiva

### Reto
- Tema: Fundamentos de las pruebas de seguridad
- Seniority: advanced-l2
- Tipo: practical
- Título: Implementación de pruebas de seguridad en un proyecto de banca
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Evaluación de riesgos y gestión — objetivo: Identificar y evaluar los riesgos de seguridad en el sistema 'BancoSeguro'. — entregable (NO resolver): Informe de evaluación de riesgos con medidas de mitigación propuestas.
- Fase 2: Identificación y corrección de vulnerabilidades — objetivo: Identificar y corregir vulnerabilidades en el código del sistema utilizando Snyk y SonarLint. — entregable (NO resolver): Informe de vulnerabilidades corregidas con detalles de las acciones tomadas.
- Fase 3: Implementación de técnicas de seguridad — objetivo: Implementar técnicas de seguridad como autenticación, autorización y criptografía en el sistema. — entregable (NO resolver): Documento que describe la implementación de técnicas de seguridad en el sistema.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: src/test/java/com/bancoseguro/runners/RunCucumberTest.java ===
package com.bancoseguro.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.bancoseguro.steps")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty,html:target/cucumber-reports/cucumber.html")
public class RunCucumberTest {
}

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
        </dependency>
        <dependency>
            <groupId>io.cucumber</groupId>
            <artifactId>cucumber-java</artifactId>
            <version>8.1.0</version>
        </dependency>
        <dependency>
            <groupId>io.cucumber</groupId>
            <artifactId>cucumber-junit-platform-engine</artifactId>
            <version>8.1.0</version>
        </dependency>
        <dependency>
            <groupId>io.jsonwebtoken</groupId>
            <artifactId>jjwt-api</artifactId>
            <version>0.13.0</version>
        </dependency>
        <dependency>
            <groupId>io.jsonwebtoken</groupId>
            <artifactId>jjwt-impl</artifactId>
            <version>0.13.0</version>
        </dependency>
        <dependency>
            <groupId>io.jsonwebtoken</groupId>
            <artifactId>jjwt-jackson</artifactId>
            <version>0.13.0</version>
        </dependency>
        <dependency>
            <groupId>net.serenity-bdd</groupId>
            <artifactId>serenity-core</artifactId>
            <version>5.4.2</version>
        </dependency>
        <dependency>
            <groupId>net.serenity-bdd</groupId>
            <artifactId>serenity-junit5</artifactId>
            <version>5.4.2</version>
        </dependency>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
        </dependency>
        <dependency>
            <groupId>org.mockito</groupId>
            <artifactId>mockito-core</artifactId>
        </dependency>
        <dependency>
            <groupId>org.mockito</groupId>
            <artifactId>mockito-junit-jupiter</artifactId>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-security</artifactId>
        </dependency>
        <dependency>
            <groupId>org.junit.platform</groupId>
            <artifactId>junit-platform-suite</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/com/bancoseguro/core/domain/model/Risk.java ===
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

// === ARCHIVO: src/main/java/com/bancoseguro/core/domain/model/RiskReport.java ===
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

// === ARCHIVO: src/main/java/com/bancoseguro/core/domain/model/Vulnerability.java ===
package com.bancoseguro.core.domain.model;

import java.util.Objects;

public record Vulnerability(
    String id,
    String description,
    VulnerabilitySeverity severity,
    String component,
    String cweId,
    String remediation) {

    public enum VulnerabilitySeverity {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public Vulnerability {
        Objects.requireNonNull(id, "Vulnerability ID cannot be null");
        Objects.requireNonNull(description, "Description cannot be null");
        Objects.requireNonNull(severity, "Severity cannot be null");
        Objects.requireNonNull(component, "Component cannot be null");
        Objects.requireNonNull(cweId, "CWE ID cannot be null");
        Objects.requireNonNull(remediation, "Remediation cannot be null");
        if (description.isBlank() || component.isBlank() || cweId.isBlank()) {
            throw new IllegalArgumentException("Description, component, and CWE ID cannot be blank");
        }
    }

    public boolean isCritical() {
        return severity == VulnerabilitySeverity.CRITICAL;
    }

    public String getFormattedVulnerability() {
        return String.format("[%s] %s (CWE-%s) in %s", severity, description, cweId, component);
    }
}

// === ARCHIVO: src/main/java/com/bancoseguro/core/domain/model/VulnerabilityReport.java ===
package com.bancoseguro.core.domain.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public record VulnerabilityReport(
    String id,
    LocalDateTime scanDate,
    List<Vulnerability> vulnerabilities,
    String scannerTool,
    String status) {

    public VulnerabilityReport {
        Objects.requireNonNull(id, "Report ID cannot be null");
        Objects.requireNonNull(scanDate, "Scan date cannot be null");
        Objects.requireNonNull(vulnerabilities, "Vulnerabilities list cannot be null");
        Objects.requireNonNull(scannerTool, "Scanner tool cannot be null");
        Objects.requireNonNull(status, "Status cannot be null");
        if (scannerTool.isBlank() || status.isBlank()) {
            throw new IllegalArgumentException("Scanner tool and status cannot be blank");
        }
    }

    public int getCriticalVulnerabilitiesCount() {
        return (int) vulnerabilities.stream()
                .filter(Vulnerability::isCritical)
                .count();
    }

    public boolean hasCriticalVulnerabilities() {
        return getCriticalVulnerabilitiesCount() > 0;
    }

    public String generateSummary() {
        return String.format("Vulnerability Report [%s] - %d vulnerabilities (%d critical) scanned by %s",
                id, vulnerabilities.size(), getCriticalVulnerabilitiesCount(), scannerTool);
    }
}

// === ARCHIVO: src/main/java/com/bancoseguro/core/domain/model/UserCredentials.java ===
package com.bancoseguro.core.domain.model;

import java.util.Objects;
import java.util.regex.Pattern;

public record UserCredentials(
    String username,
    String password,
    String role,
    boolean accountLocked,
    boolean credentialsExpired) {

    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
        "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$");

    public UserCredentials {
        Objects.requireNonNull(username, "Username cannot be null");
        Objects.requireNonNull(password, "Password cannot be null");
        Objects.requireNonNull(role, "Role cannot be null");
        if (username.isBlank() || password.isBlank() || role.isBlank()) {
            throw new IllegalArgumentException("Username, password, and role cannot be blank");
        }
        if (!isPasswordValid(password)) {
            throw new IllegalArgumentException("Password does not meet security requirements");
        }
    }

    private boolean isPasswordValid(String password) {
        return PASSWORD_PATTERN.matcher(password).matches();
    }

    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }

    public boolean isActive() {
        return !accountLocked && !credentialsExpired;
    }

    public String getMaskedPassword() {
        return "*".repeat(password.length());
    }

    public UserCredentials lockAccount() {
        return new UserCredentials(username, password, role, true, credentialsExpired);
    }

    public UserCredentials expireCredentials() {
        return new UserCredentials(username, password, role, accountLocked, true);
    }
}

// === ARCHIVO: src/main/java/com/bancoseguro/infrastructure/adapters/outbound/SnykClient.java ===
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

// === ARCHIVO: src/main/java/com/bancoseguro/infrastructure/adapters/outbound/VulnerabilityScannerAdapter.java ===
// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.bancoseguro.infrastructure.adapters.outbound;

import com.bancoseguro.core.domain.model.Vulnerability;
import com.bancoseguro.core.domain.model.VulnerabilityReport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
public class VulnerabilityScannerAdapter {

    private static final Logger logger = LoggerFactory.getLogger(VulnerabilityScannerAdapter.class);

    private final SnykClient snykClient;
    private final SonarLintClient sonarLintClient;

    public VulnerabilityScannerAdapter(SnykClient snykClient, SonarLintClient sonarLintClient) {
        this.snykClient = snykClient;
        this.sonarLintClient = sonarLintClient;
    }

    public VulnerabilityReport scan() {
      throw new UnsupportedOperationException("TODO(reto): scan");
    }

    private VulnerabilityReport invokeSnykScan(List<Vulnerability> allVulnerabilities, List<String> warnings) {
      throw new UnsupportedOperationException("TODO(reto): invokeSnykScan");
    }

    private VulnerabilityReport invokeSonarLintScan(List<Vulnerability> allVulnerabilities, List<String> warnings) {
      throw new UnsupportedOperationException("TODO(reto): invokeSonarLintScan");
    }

    private List<Vulnerability> filterCriticalVulnerabilities(List<Vulnerability> vulnerabilities) {
      throw new UnsupportedOperationException("TODO(reto): filterCriticalVulnerabilities");
    }

    private String determineStatus(List<Vulnerability> criticalVulnerabilities, List<String> warnings) {
      throw new UnsupportedOperationException("TODO(reto): determineStatus");
    }

    public VulnerabilityReport mapResults(List<Vulnerability> rawVulnerabilities) {
      throw new UnsupportedOperationException("TODO(reto): mapResults");
    }
}

// === ARCHIVO: src/main/java/com/bancoseguro/infrastructure/adapters/outbound/SonarLintClient.java ===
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
```
