# Automatizacion E2E DemoBlaze - README

## Descripcion
Suite de pruebas automatizadas end-to-end (E2E) para el flujo de compra en la plataforma DemoBlaze
(https://www.demoblaze.com/) utilizando Serenity BDD 3.9.8 con el patron Screenplay,
Cucumber 7.14.0 y Selenium 4.15.0.

## Requisitos Previos
- Java 17 instalado en el sistema (verificado con Java 17.0.12)
- Google Chrome (ultima version, WebDriverManager lo descarga automaticamente)
- Git para clonar el repositorio
- Gradle 8.8 (incluido en el Gradle Wrapper del proyecto)
  NOTA: En Windows, el wrapper requiere descarga de internet en el primer uso.
  Alternativa sin internet: usar Gradle 8.8 previamente instalado.

## Instalacion

1. Clonar el repositorio
   git clone https://github.com/tu-usuario/demoblaze-serenity-automation.git
   cd demoblaze-serenity-automation/automation-e2e-demoblaze

2. Verificar Java
   java -version
   (Debe mostrar: openjdk 17 o similar)

3. Descargar dependencias
   Linux / macOS:    ./gradlew build -x test
   Windows CMD:      gradlew.bat build -x test
   Windows con Gradle instalado: gradle build -x test

## Estructura del Proyecto

automation-e2e-demoblaze/
+-- src/
|   +-- test/
|       +-- java/
|       |   +-- com/demoblaze/
|       |       +-- stepdefinitions/     # Implementacion de pasos Gherkin
|       |       +-- tasks/               # Acciones del usuario (Patron Screenplay)
|       |       +-- questions/           # Validaciones/Preguntas
|       |       +-- pages/               # Page Objects con localizadores
|       |       +-- runners/             # EjecutorDePruebas.java (Cucumber)
|       |       +-- models/              # Modelos de datos
|       +-- resources/
|           +-- features/
|           |   +-- shopping_flow.feature     # Flujo principal E2E
|           |   +-- error_scenarios.feature   # Escenarios opcionales
|           +-- serenity.properties      # Configuracion de Serenity
+-- .github/
|   +-- workflows/
|       +-- test.yml                     # Pipeline CI/CD GitHub Actions
+-- build.gradle                         # Configuracion Gradle
+-- settings.gradle                      # Configuracion del proyecto
+-- gradlew                              # Gradle Wrapper (Linux/Mac)
+-- gradlew.bat                          # Gradle Wrapper (Windows)
+-- README.txt                           # Este archivo
+-- conclusiones.txt                     # Hallazgos y conclusiones

## Ejecucion de Pruebas

Opcion 1: Ejecutar todas las pruebas (modo visible con Chrome)
   Linux / macOS:   ./gradlew test
   Windows CMD:     gradlew.bat test
   Windows PowerShell con Gradle instalado: gradle test

Opcion 2: Ejecutar en modo headless (sin ventana del navegador)
   Editar src/test/resources/serenity.properties y cambiar:
     webdriver.headless.mode=true
   Luego: ./gradlew test

Opcion 3: Ejecutar pruebas por etiqueta (tag)
   ./gradlew testByTag -Ptags="critico"

Opcion 4: Ejecutar con informacion detallada (debug)
   ./gradlew test --info

Opcion 5: Limpiar y ejecutar desde cero
   ./gradlew clean test

## Ejecucion Rapida - Windows PowerShell (sin internet)

   Set-Location "automation-e2e-demoblaze"
   gradle test

   (Reemplazar "gradle" con la ruta completa si Gradle no esta en el PATH)

## Ver Resultados

Reporte Serenity HTML (principal):
   target/site/serenity/index.html

   Abrir en Windows:  Start-Process target\site\serenity\index.html
   Abrir en macOS:    open target/site/serenity/index.html
   Abrir en Linux:    xdg-open target/site/serenity/index.html

Reporte de Test HTML (Gradle):
   build/reports/tests/test/index.html

Reporte Cucumber JSON:
   build/cucumber-reports/cucumber.json

## Configuracion del Navegador

Cambiar a modo headless:
   En serenity.properties: webdriver.headless.mode=true

Cambiar a Firefox:
   En serenity.properties: webdriver.driver=firefox

## Patron Screenplay - Ejemplos de Uso

Tasks (Acciones del Usuario) - src/test/java/com/demoblaze/tasks/

   actor.attemptsTo(
       SeleccionarYAgregarProductosAlCarrito.productos("Samsung galaxy s6", "Nokia lumia 1520")
   );

   actor.attemptsTo(VisualizarCarritoDeCompras.paraVerificar());

   actor.attemptsTo(
       CompletarFormularioDeCompra.conDatos()
           .nombre("Juan Perez")
           .pais("Colombia")
           .ciudad("Bogota")
           .numeroTarjeta("4532111111111111")
           .mes("12")
           .anio("2025")
   );

Questions (Validaciones) - src/test/java/com/demoblaze/questions/

   actor.should(
       seeThat(MensajeDeConfirmacion.estaVisible(), is(true))
   );

## Solucion de Problemas

gradlew no funciona en Windows sin internet:
   El Gradle Wrapper intenta descargar Gradle en el primer uso.
   Solucion: Instalar Gradle 8.8 globalmente y ejecutar: gradle test

ChromeDriver incompatible:
   WebDriverManager (incluido) descarga automaticamente la version correcta.
   No se necesita configuracion manual del ChromeDriver.

Error en step definitions:
   Verificar que EjecutorDePruebas.java tiene:
     glue = "com.demoblaze.stepdefinitions"
   Verificar que los feature files tienen en la primera linea:
     # language: es

Java version incorrecta:
   El proyecto requiere Java 17. Verificar con: java -version

## Integracion CI/CD

El archivo .github/workflows/test.yml ejecuta automaticamente las pruebas
en GitHub Actions en cada push o Pull Request a la rama main/master.

El pipeline:
  1. Configura Java 17
  2. Instala Google Chrome
  3. Ejecuta ./gradlew test en modo headless
  4. Publica el reporte Serenity como artefacto descargable

## Licencia

Este proyecto esta bajo licencia MIT.