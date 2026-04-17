================================================================================
ARQUITECTURA DEL PROYECTO KARATE - DEMOBLAZE
================================================================================

Documento: Decisiones Arquitectonicas y Estructura del Proyecto
Fecha: 2026-04-17
Autor: Bernabe Mercado Vergara
Status: DRAFT


1. DECISION: Framework de Testing — Karate vs Serenity BDD
=============================================================

Context:
  EJERCICIO 1 utiliza Serenity BDD para testing E2E UI.
  EJERCICIO 2 requiere testing de API REST (sin navegador).

Decision:
  Usar Apache Karate para EJERCICIO 2.

Rationale:
  ✅ Karate es optimo para testing de APIs REST
  ✅ Gherkin nativo sin necesidad de Java programacion
  ✅ Assertions integradas para JSON
  ✅ Reportes HTML automaticos
  ✅ Liviano (solo HTTP, no WebDriver)
  ✅ Comunidad activa y documentacion clara

Alternatives considered:
  1. Serenity BDD + RestAssured: Viable pero mas boilerplate Java
  2. Postman/Newman: Funciona pero menos controlado en CI/CD
  3. REST Assured (puro Java): Requiere escribir toda la logica en Java

Impact:
  - Learning curve para Karate (pero muy suave si sabes Gherkin)
  - Integracion con Gradle directa (sin plugins extra)
  - Reportes HTML nativos (no requiere plugins)


2. DECISION: Estructura de Directorios — Feature Files
======================================================

Context:
  Necesitamos organizar dos suites: signup y login.

Decision:
  Agrupar features por dominio: src/test/resources/demoblaze/auth/

Structure:
  demoblaze/
  ├── auth/                          (dominio: autenticacion)
  │   ├── signup.feature             (HU-01: registro)
  │   └── login.feature              (HU-02: autenticacion)
  └── data/                          (si fueran necesarios datos externos)
      └── usuarios.json              (usuarios de prueba)

Rationale:
  ✅ Facil de navegar y mantener
  ✅ Agrupa por dominio funcional
  ✅ Escalable: se pueden agregar mas features (ej: payment, orders)
  ✅ Karate carga recursivamente: test runner ve todos los .feature

Alternatives:
  1. Un archivo .feature por caso (verboso)
  2. Todo en un archivo signup-login.feature (mezclado)


3. DECISION: Escenarios — Cobertura de Casos
=============================================

Context:
  Necesitamos probar:
  - HU-01 Signup: usuario nuevo + duplicado
  - HU-02 Login: credenciales validas + password incorrecto + usuario inexistente

Decision:
  signup.feature: 2 escenarios
    1. Happy path: usuario nuevo → 200 OK, success=true
    2. Error path: usuario duplicado → 200 OK, success=false

  login.feature: 3 escenarios
    1. Happy path: credenciales validas → 200 OK, success=true
    2. Error path: password incorrecto → 200 OK, success=false
    3. Error path: usuario inexistente → 200 OK, success=false

Rationale:
  ✅ Cubre todos los casos de la especificacion
  ✅ Escenarios independientes (no dependen entre si)
  ✅ Datos generados dinamicamente (timestamp) evita conflictos

Alternative:
  - Usar Scenario Outline con @Parametrized (mas complejo)


4. DECISION: Datos de Prueba — Generacion Dinamica
=================================================

Context:
  Signup requiere usernames unicos. ¿Como evitar duplicados entre ejecuciones?

Decision:
  Usar timestamp dinamico: testuser_<TIMESTAMP>
  Ej: testuser_1713367234523

Rationale:
  ✅ Garantiza unicidad entre ejecuciones
  ✅ No requiere limpieza entre runs
  ✅ Facilmente rastreable en logs
  ✅ Karate tiene funcion timestamp() nativa

Alternative:
  - Usar UUID (mas random pero menos legible)
  - Generar numero aleatorio (podria colisionar)
  - Pre-crear usuario de prueba (requiere setup/teardown)


5. DECISION: Credenciales para Login
===================================

Context:
  Los escenarios de login necesitan un usuario existente.
  ¿Como garantizar que exista?

Decision:
  Hardcodear usuario pre-existente: "testuser_1726"
  
  Supuesto: Este usuario ya fue creado manualmente en DemoBlaze.

Setup recomendado (manual, una sola vez):
  curl -X POST https://api.demoblaze.com/signup \
       -H "Content-Type: application/json" \
       -d '{"username":"testuser_1726","password":"password123"}'

Rationale:
  ✅ Tests de login son independientes de tests de signup
  ✅ No hay dependencias circulares
  ✅ Simula usuario real que ya existe

Alternative:
  - Crear usuario en @Before de cada escenario (overhead)
  - Usar tabla de datos externa CSV (mas complejidad)


6. DECISION: Validacion de Respuestas — Flexible vs Estricta
===========================================================

Context:
  No sabemos exactamente la estructura de respuestas de DemoBlaze.
  ¿Como validar sin ser demasiado restrictivo?

Decision:
  Usar match flexibles con "||" (OR lógico):
  
    match response.success == true
      || match response contains { userId: '#number' }
      || match response contains { token: '#string' }

Rationale:
  ✅ Soporta variaciones en respuestas
  ✅ Si endpoint retorna userId O token, pasa
  ✅ No falla si estructura es ligeramente diferente
  ✅ Primeros tests son exploratorios

Nota:
  Segun la especificacion, esto es un supuesto que validaremos en conclusiones.txt


7. DECISION: Test Runners — Clase vs Anotacion
============================================

Context:
  Karate soporta:
  - Test runner como clase (heredar de Karate)
  - Test runner como anotacion (@Karate.Test)

Decision:
  Usar clase DemoBlazeRunner que extiende Karate.

Code:
  ```java
  public class DemoBlazeRunner {
      @Karate.Test
      Karate testAll() { ... }
      
      @Karate.Test
      Karate testSignup() { ... }
      
      @Karate.Test
      Karate testLogin() { ... }
  }
  ```

Rationale:
  ✅ Permite multiples metodos @Karate.Test
  ✅ Cada metodo es una "suite" logica separada
  ✅ Reportes separados por cada metodo
  ✅ Integra bien con JUnit 5 / Maven Surefire


8. DECISION: Configuracion — karate-config.js
============================================

Context:
  Karate necesita baseUrl, headers comunes, timeouts, etc.

Decision:
  Centralizar en karate-config.js:
  
  ```javascript
  var config = {
    baseUrl: 'https://api.demoblaze.com',
    contentType: 'application/json',
    maxRetries: 2,
    connectTimeout: 5000,
    readTimeout: 10000
  };
  ```

Rationale:
  ✅ DRY: baseUrl definido una sola vez
  ✅ Facil cambiar entre ambientes (dev, qa, prod)
  ✅ Timeouts sensatos para API publica
  ✅ Karate carga automaticamente este archivo

Alternativa:
  - Hardcodear en cada feature (no escalable)


9. DECISION: Logging — Logback vs Console
=========================================

Context:
  Necesitamos logs para debugging.

Decision:
  Usar Logback (via SLF4J):
  - Logs a console (para desarrollo)
  - Logs a archivo (para auditoria)

Configuration:
  logback-test.xml centraliza niveles y appenders:
  - CONSOLE: patron con timestamp + nivel
  - FILE: target/logs/karate-tests.log (rotativo)

Rationale:
  ✅ Karate soporta Logback nativamente
  ✅ Logs en archivo facilitan debug post-ejecucion
  ✅ Rotacion por tamaño evita archivos enormes
  ✅ Nivel DEBUG para Karate

Alternative:
  - Solo console (no persiste)
  - Archivo sin rotacion (puede crecer indefinidamente)


10. DECISION: Reportes HTML — Karate nativo
==========================================

Context:
  Necesitamos reportes para ver resultados.

Decision:
  Usar reportes HTML nativos de Karate (generados automaticamente):
  
  target/karate-reports/karate-summary.html

Features:
  - Resumen de tests pass/fail
  - Detalles de cada escenario
  - Request/Response payloads
  - Tiempos de ejecucion
  - Logs incrustados

Rationale:
  ✅ Generado automaticamente (sin plugin extra)
  ✅ Información completa y navegable
  ✅ Facil de compartir (archivo HTML aislado)

Alternative:
  - JUnit Report (menos detalle para APIs)
  - Maven Surefire Report (mas overhead)


11. DECISION: Estructura de Proyecto — Sub-proyecto vs Repositorio Separado
==========================================================================

Context:
  EJERCICIO 1 esta en automation-e2e-demoblaze/
  EJERCICIO 2 puede estar en:
  a) reto-karate/ (mismo repositorio)
  b) Repositorio GitHub separado

Decision:
  Opcion A: reto-karate/ dentro de asd-main (mismo repositorio)

Estructura:
  asd-main/
  ├── automation-e2e-demoblaze/    (EJERCICIO 1)
  ├── reto-karate/                 (EJERCICIO 2) ← AQUI
  ├── .github/
  │   ├── specs/
  │   │   ├── flujo-compra-demoblaze.spec.md
  │   │   └── api-authentication-karate.spec.md
  │   └── requirements/
  └── README.md

Rationale:
  ✅ Mantiene todo en un repositorio (historial unificado)
  ✅ Facilita auditar ambos ejercicios juntos
  ✅ Specs centralizadas en .github/
  ✅ Flujo ASDD aplicado a ambos

Alternative (Opcion B):
  Repositorio separado: github.com/usuario/reto-karate-api
  (Ventaja: separacion clara, desventaja: duplicacion de .github/)


12. DECISION: Build Tool — Gradle
================================

Context:
  EJERCICIO 1 usa Gradle.
  ¿Usar el mismo para EJERCICIO 2?

Decision:
  Si, usar Gradle con su propio build.gradle en reto-karate/

Rationale:
  ✅ Consistencia con EJERCICIO 1
  ✅ Ya tenemos experiencia
  ✅ Gradle maneja bien multiples subproyectos (si son necesarios)
  ✅ Wrapper (.bat/.sh) permite ejecutar sin instalacion global

Alternative:
  - Maven: Funciona pero diferente a EJERCICIO 1
  - CLI de Karate: Menos control y CI/CD


13. DECISION: Entregables — README.txt + conclusiones.txt
========================================================

Context:
  EJERCICIO 2 requiere:
  1. README.txt con instrucciones paso a paso
  2. conclusiones.txt con hallazgos

Decision:
  Ambos files en la raiz de reto-karate/:
  
  README.txt:
    - Requisitos (Java 17+, Gradle)
    - Instrucciones de instalacion
    - Comandos de ejecucion (all, signup, login)
    - Ubicacion de reportes
    - Troubleshooting
    - Links util es
  
  conclusiones.txt:
    - Template con secciones guiadas
    - Usuario completa DESPUES de ejecutar
    - Hallazgos de comportamiento API
    - Analisis de seguridad
    - Limitaciones observadas

Rationale:
  ✅ Cumple requisitos del EJERCICIO 2
  ✅ Facilita reproduccion por terceros
  ✅ Documenta hallazgos encontrados
  ✅ Template guia la investigacion

Alternative:
  - Markdown (.md) en lugar de .txt (menos compatible)


14. DECISION: Scripts de Ejecucion Rapida
========================================

Context:
  Usuarios podrian no saber comando Gradle exacto.

Decision:
  Crear scripts convenience:
  - run-tests.bat (Cmd/Batch)
  - run-tests.ps1 (PowerShell)

Features:
  - ./run-tests.bat all       (todas las pruebas)
  - ./run-tests.bat signup    (solo signup)
  - ./run-tests.bat login     (solo login)
  - Abre reporte HTML automaticamente

Rationale:
  ✅ Simplifica ejecucion para no-tecnico
  ✅ Colores en output (visualizacion)
  ✅ Verifica Java antes de ejecutar
  ✅ Abre reportes automaticamente

Alternative:
  - Solo Gradle (requer e conocimiento)


================================================================================
RESUMEN ARQUITECTONICO
================================================================================

Stack Tecnologico:
  - Java 17
  - Gradle 8.8 (build tool)
  - Karate 1.4.0 (testing API)
  - JUnit 5.9.2 (test runner)
  - Logback 1.4.7 (logging)

Artefactos:
  - 2 Feature files (signup.feature, login.feature)
  - 2 Test runners (DemoBlazeRunner, DemoBlazeSuite)
  - Configuracion Karate (karate-config.js)
  - Configuracion Logback (logback-test.xml)

Entregables:
  - README.txt (instrucciones)
  - conclusiones.txt (hallazgos)
  - build.gradle (dependencias)
  - .gitignore (exclusiones)

Ejecucion:
  $ ./gradlew test                  (todas)
  $ ./run-tests.bat [all|signup|login]  (scripts convenience)

Reportes:
  target/karate-reports/karate-summary.html (HTML navegable)
  target/logs/karate-tests.log (archivo log)


================================================================================
Fin del documento arquitectonico
================================================================================
