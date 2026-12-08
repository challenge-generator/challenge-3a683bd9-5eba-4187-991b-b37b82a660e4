# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Implementación de pruebas de seguridad en un proyecto de banca**.

| | |
|---|---|
| Tema | Fundamentos de las pruebas de seguridad |
| Nivel | advanced-l2 |
| Chapter | Calidad de Software |
| Especialidad | Automatizador |
| Stack | Java / Spring Boot 3.3 |
| Patron arquitectonico | hexagonal/clean con capas de testing dedicadas |
| Tiempo estimado | 10 horas |

## Herramientas

- **Owasp ZAP**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Snyk**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **SonarLint**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Seguridad**: Tecnologia del perfil del candidato: el reto se resuelve con ella.

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz con el runner y el plugin de reportes`
- `src/test/resources/features con los .feature en Gherkin`
- `src/test/java/.../runners con el runner`
- `src/test/java/.../pages o /tasks con Page Objects o Screenplay`
- `src/test/java/.../steps con los step definitions`
- `serenity.conf o config del entorno`

Trampas conocidas:

- Sin parent POM que gestione versiones, TODA dependencia lleva su `<version>` completa de tres segmentos.
- El groupId de Serenity es `net.serenity-bdd`, NO `org.serenity-bdd`. Con el groupId equivocado el artefacto no existe y el build muere resolviendo dependencias.
- Coordenadas exactas de lo mas usado: Selenium `org.seleniumhq.selenium:selenium-java`, Rest Assured `io.rest-assured:rest-assured`, Karate `com.intuit.karate:karate-junit5`, Cucumber `io.cucumber:cucumber-java`.
- JUnit 5 se declara con `junit-jupiter` (agregador) y necesita `maven-surefire-plugin` reciente para ejecutarse.
- Serenity y Cucumber tienen que ser de lineas compatibles entre si; mezclarlas rompe el runner.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- com.h2database:h2
- io.cucumber:cucumber-java 8.1.0
- io.cucumber:cucumber-junit-platform-engine 8.1.0
- io.jsonwebtoken:jjwt-api 0.13.0
- io.jsonwebtoken:jjwt-impl 0.13.0
- io.jsonwebtoken:jjwt-jackson 0.13.0
- net.serenity-bdd:serenity-core 5.4.2
- net.serenity-bdd:serenity-junit5 5.4.2
- org.junit.jupiter:junit-jupiter
- org.mockito:mockito-core
- org.mockito:mockito-junit-jupiter
- org.projectlombok:lombok
- org.springframework.boot:spring-boot-starter-data-jpa
- org.springframework.boot:spring-boot-starter-security

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Evaluación de riesgos y gestión**: Informe de evaluación de riesgos con medidas de mitigación propuestas.
- **Fase 2 — Identificación y corrección de vulnerabilidades**: Informe de vulnerabilidades corregidas con detalles de las acciones tomadas.
- **Fase 3 — Implementación de técnicas de seguridad**: Documento que describe la implementación de técnicas de seguridad en el sistema.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/com/bancoseguro/infrastructure/adapters/outbound/VulnerabilityScannerAdapter.java` — La pieza p2 (Integración con herramientas de escaneo de vulnerabilidades, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Evaluación de riesgos y gestión | Modelado de riesgos con impacto y probabilidad | — | El informe de evaluación de riesgos lista al menos 5 riesgos con su impacto y probabilidad.; Cada riesgo incluye una medida de mitigación concreta y priorizada.; El modelo de riesgos es probado con casos de aceptación que validan su lógica de priorización. | — | — |
| f2 — Identificación y corrección de vulnerabilidades | Integración con herramientas de escaneo de vulnerabilidades | `src/main/java/com/bancoseguro/infrastructure/adapters/outbound/VulnerabilityScannerAdapter.java:VulnerabilityScannerAdapter` | Snyk y SonarLint reportan cero vulnerabilidades críticas en el código corregido.; Las correcciones aplicadas siguen patrones seguros documentados en el informe.; Los casos de aceptación prueban que las correcciones mitigan las vulnerabilidades reportadas. | — | — |
| f3 — Implementación de técnicas de seguridad | Prevención de inyección SQL mediante sanitización y consultas parametrizadas | — | El sistema implementa autenticación JWT con tokens firmados y expiración.; La autorización RBAC restringe accesos según roles definidos.; Las contraseñas se almacenan con hashing seguro (bcrypt) y se validan correctamente.; Los casos de aceptación prueban escenarios de error como tokens inválidos o roles insuficientes. | — | — |
| f3 — Implementación de técnicas de seguridad | Implementación de autenticación JWT y autorización RBAC | — | El sistema implementa autenticación JWT con tokens firmados y expiración.; La autorización RBAC restringe accesos según roles definidos.; Las contraseñas se almacenan con hashing seguro (bcrypt) y se validan correctamente.; Los casos de aceptación prueban escenarios de error como tokens inválidos o roles insuficientes. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| conoce SQL inyection, y realiza algunas validaciones por experencia pero casi no relaciona conceptos | sin ubicar | Restriccion no verificada en sin ubicar |
| conoce SQL inyection, y realiza algunas validaciones por experencia pero casi no relaciona conceptos | sin ubicar | Restriccion no verificada en sin ubicar |
| conoce SQL inyection, y realiza algunas validaciones por experencia pero casi no relaciona conceptos | chequeo estatico (code): exige `PreparedStatement`, `setParameter`; prohibe `${`, `concat(`, `raw(` | Restriccion no verificada en chequeo estatico (code): exige `PreparedStatement`, `setParameter`; prohibe `${`, `concat(`, `raw(` |

## Lo que falta y tenes que completar

### 1. Boilerplate del stack (1)

Sin esto el proyecto no compila ni arranca. **Es tu trabajo crearlo**, y no toca nada de lo pedagogico: es andamiaje del stack.

- [ ] **XSteps.java** — Sin los step definitions, los pasos Gherkin no tienen implementacion y Cucumber falla con "step undefined".

### 2. Referencias colgando (1)

Salieron de un analisis estatico del codigo que SI esta en el repo. Cada una rompe la compilacion:

- [ ] `src/main/java/com/bancoseguro/core/domain/model/Risk.java` — `RiskLevel.name`
      Se invoca `name` sobre `RiskLevel`, pero esa clase no declara ese metodo. Agregalo con su implementacion real, o usa uno de los que si declara.

### Presentes (10)

- `src/test/java/com/bancoseguro/runners/RunCucumberTest.java`
- `pom.xml`
- `src/main/java/com/bancoseguro/core/domain/model/Risk.java`
- `src/main/java/com/bancoseguro/core/domain/model/RiskReport.java`
- `src/main/java/com/bancoseguro/core/domain/model/Vulnerability.java`
- `src/main/java/com/bancoseguro/core/domain/model/VulnerabilityReport.java`
- `src/main/java/com/bancoseguro/core/domain/model/UserCredentials.java`
- `src/main/java/com/bancoseguro/infrastructure/adapters/outbound/SnykClient.java`
- `src/main/java/com/bancoseguro/infrastructure/adapters/outbound/VulnerabilityScannerAdapter.java`
- `src/main/java/com/bancoseguro/infrastructure/adapters/outbound/SonarLintClient.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/bancoseguro/core/domain/model` (presente)
- `src/main/java/com/bancoseguro/core/domain/service` (ausente)
- `src/main/java/com/bancoseguro/core/domain/port` (ausente)
- `src/main/java/com/bancoseguro/infrastructure/adapters/inbound` (ausente)
- `src/main/java/com/bancoseguro/infrastructure/adapters/outbound` (presente)
- `src/main/java/com/bancoseguro/infrastructure/config` (ausente)
- `src/main/java/com/bancoseguro/infrastructure/security` (ausente)
- `src/test/java/com/bancoseguro/core/domain/service` (ausente)
- `src/test/java/com/bancoseguro/infrastructure/adapters/outbound` (ausente)
- `src/test/resources/features` (ausente)
- `src/test/resources/data` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **hexagonal/clean con capas de testing dedicadas**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Calidad de Software, Especialidad Automatizador, Tecnología Seguridad, Advanced L2
- Brecha que el reto ataca: Comprende conceptos relacionados con las pruebas de seguridad, como: evaluación de riesgos y su gestión, la identificación de vulnerabilidades, las técnicas de inyección SQL, la autenticación, la autorización y la criptografía aplicados en proyectos de manera efectiva

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
