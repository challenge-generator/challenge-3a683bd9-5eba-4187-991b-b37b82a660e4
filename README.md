# Implementación de pruebas de seguridad en un proyecto de banca

En un proyecto de banca, es crucial garantizar la seguridad de los datos y transacciones. El objetivo de este reto es comprender y aplicar conceptos de pruebas de seguridad, incluyendo la evaluación de riesgos, identificación de vulnerabilidades, técnicas de inyección SQL, autenticación, autorización y criptografía. El proyecto en cuestión es 'BancoSeguro', un sistema de banca en línea que maneja transacciones financieras y datos personales de los clientes. El sistema debe cumplir con las siguientes restricciones: conocer SQL injection y realizar algunas validaciones por experiencia, pero casi no relacionar conceptos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Fundamentos de las pruebas de seguridad |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.3
- **Version:** 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Evaluación de riesgos y gestión

**Objetivo:** Identificar y evaluar los riesgos de seguridad en el sistema 'BancoSeguro'.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Realiza una evaluación de riesgos utilizando Owasp ZAP para identificar posibles vulnerabilidades en el sistema.
- Documenta los riesgos identificados y propone medidas de mitigación.

**Entregable:** Informe de evaluación de riesgos con medidas de mitigación propuestas.

<details>
<summary>Pistas de conocimiento</summary>

- Considera los diferentes tipos de riesgos y su impacto en el sistema.
- Investiga las mejores prácticas para la gestión de riesgos en proyectos de banca.

</details>

### Fase 2: Identificación y corrección de vulnerabilidades

**Objetivo:** Identificar y corregir vulnerabilidades en el código del sistema utilizando Snyk y SonarLint.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Utiliza Snyk para escanear el código del sistema y identificar vulnerabilidades.
- Corrige las vulnerabilidades identificadas utilizando SonarLint.
- Documenta las vulnerabilidades corregidas y las acciones tomadas.

**Entregable:** Informe de vulnerabilidades corregidas con detalles de las acciones tomadas.

<details>
<summary>Pistas de conocimiento</summary>

- Familiarízate con las funcionalidades de Snyk y SonarLint.
- Investiga las mejores prácticas para la corrección de vulnerabilidades en proyectos de banca.

</details>

### Fase 3: Implementación de técnicas de seguridad

**Objetivo:** Implementar técnicas de seguridad como autenticación, autorización y criptografía en el sistema.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa un sistema de autenticación y autorización utilizando las mejores prácticas de seguridad.
- Aplica técnicas de criptografía para proteger los datos sensibles del sistema.
- Documenta la implementación de las técnicas de seguridad.

**Entregable:** Documento que describe la implementación de técnicas de seguridad en el sistema.

<details>
<summary>Pistas de conocimiento</summary>

- Investiga las mejores prácticas para la implementación de autenticación, autorización y criptografía en proyectos de banca.
- Considera los diferentes tipos de ataques y cómo proteger el sistema contra ellos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son las pruebas de seguridad y por qué son importantes en un proyecto de banca?
- **paraQueSirve**: ¿Para qué sirve la autenticación y la autorización en un sistema de banca en línea?
- **comoSeUsa**: ¿Cómo se utiliza Owasp ZAP para identificar vulnerabilidades en un sistema?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar técnicas de seguridad en un proyecto de banca?
- **queDecisionesImplica**: ¿Qué decisiones implica la implementación de criptografía en un sistema de banca en línea?

## Criterios de Evaluacion

- Evaluación de riesgos y gestión documentada.
- Vulnerabilidades identificadas y corregidas utilizando Snyk y SonarLint.
- Implementación de técnicas de seguridad como autenticación, autorización y criptografía.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Evaluación de riesgos y gestión | Modelado de riesgos con impacto y probabilidad | — | El informe de evaluación de riesgos lista al menos 5 riesgos con su impacto y probabilidad.; Cada riesgo incluye una medida de mitigación concreta y priorizada.; El modelo de riesgos es probado con casos de aceptación que validan su lógica de priorización. | — | — |
| f2 — Identificación y corrección de vulnerabilidades | Integración con herramientas de escaneo de vulnerabilidades | `src/main/java/com/bancoseguro/infrastructure/adapters/outbound/VulnerabilityScannerAdapter.java:VulnerabilityScannerAdapter` | Snyk y SonarLint reportan cero vulnerabilidades críticas en el código corregido.; Las correcciones aplicadas siguen patrones seguros documentados en el informe.; Los casos de aceptación prueban que las correcciones mitigan las vulnerabilidades reportadas. | — | — |
| f3 — Implementación de técnicas de seguridad | Prevención de inyección SQL mediante sanitización y consultas parametrizadas | — | El sistema implementa autenticación JWT con tokens firmados y expiración.; La autorización RBAC restringe accesos según roles definidos.; Las contraseñas se almacenan con hashing seguro (bcrypt) y se validan correctamente.; Los casos de aceptación prueban escenarios de error como tokens inválidos o roles insuficientes. | — | — |
| f3 — Implementación de técnicas de seguridad | Implementación de autenticación JWT y autorización RBAC | — | El sistema implementa autenticación JWT con tokens firmados y expiración.; La autorización RBAC restringe accesos según roles definidos.; Las contraseñas se almacenan con hashing seguro (bcrypt) y se validan correctamente.; Los casos de aceptación prueban escenarios de error como tokens inválidos o roles insuficientes. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| conoce SQL inyection, y realiza algunas validaciones por experencia pero casi no relaciona conceptos | sin ubicar | Restriccion no verificada en sin ubicar |
| conoce SQL inyection, y realiza algunas validaciones por experencia pero casi no relaciona conceptos | sin ubicar | Restriccion no verificada en sin ubicar |
| conoce SQL inyection, y realiza algunas validaciones por experencia pero casi no relaciona conceptos | chequeo estatico (code): exige `PreparedStatement`, `setParameter`; prohibe `${`, `concat(`, `raw(` | Restriccion no verificada en chequeo estatico (code): exige `PreparedStatement`, `setParameter`; prohibe `${`, `concat(`, `raw(` |

## Herramientas

- **Owasp ZAP**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Snyk**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **SonarLint**: Tecnologia pedida para este reto: forma parte del stack con el que se resuelve el ejercicio.
- **Seguridad**: Tecnologia del perfil del candidato: el reto se resuelve con ella.

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
