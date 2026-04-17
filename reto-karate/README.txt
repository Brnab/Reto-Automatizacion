================================================================================
RETO KARATE - PRUEBAS API REST DEMOBLAZE
================================================================================

DESCRIPCION
-----------
Suite de pruebas automatizadas para los endpoints de autenticacion de DemoBlaze:
  - POST /signup: Registro de nuevos usuarios
  - POST /login: Autenticacion de usuarios

Framework: Apache Karate (Framework de pruebas API REST basado en BDD)
Lenguaje: Gherkin (en español)
Base de datos: API publica de DemoBlaze (https://api.demoblaze.com)


REQUISITOS
----------
1. Java 17 o superior
   - Descargar: https://www.oracle.com/java/technologies/downloads/
   - Verificar: java -version

2. Gradle 8.8 (incluido en el proyecto via wrapper)
   - Verificar: ./gradlew --version (Windows: gradlew.bat --version)

3. Git (para clonar el repositorio)
   - Descargar: https://git-scm.com/download/win

4. Navegador web (opcional, para ver reportes HTML)
   - Chrome, Firefox, Safari o Edge


INSTALACION Y CONFIGURACION
----------------------------

Paso 1: Clonar el repositorio
  $ git clone https://git.sofka.com.co/bernabe.mercado/reto-automatizacion.git
  $ cd reto-automatizacion/reto-karate

Paso 2: Verificar la estructura del proyecto
  reto-karate/
  ├── build.gradle
  ├── README.txt (este archivo)
  ├── conclusiones.txt
  ├── src/
  │   └── test/
  │       ├── java/demoblaze/
  │       │   ├── DemoBlazeRunner.java
  │       │   └── DemoBlazeSuite.java
  │       └── resources/
  │           ├── karate-config.js
  │           ├── demoblaze/
  │           │   └── auth/
  │           │       ├── signup.feature
  │           │       └── login.feature
  │           └── logback-test.xml
  └── target/ (generado despues de ejecutar)

Paso 3: Descarga de dependencias (primera ejecucion)
  $ ./gradlew build --rerun-tasks
  (En Windows: gradlew.bat build --rerun-tasks)

  Esto descargara:
  - Karate 1.4.0
  - JUnit 5
  - SLF4J + Logback
  - Jackson (JSON processing)


EJECUCION DE PRUEBAS
--------------------

Opcion A: Ejecutar todas las pruebas
  $ ./gradlew test
  (En Windows: gradlew.bat test)

  Salida esperada:
    BUILD SUCCESSFUL in XXs
    4 tests completed, 4 passed

Opcion B: Ejecutar solo pruebas de Signup
  $ ./gradlew test --tests demoblaze.DemoBlazeRunner.testSignup
  (En Windows: gradlew.bat test --tests demoblaze.DemoBlazeRunner.testSignup)

Opcion C: Ejecutar solo pruebas de Login
  $ ./gradlew test --tests demoblaze.DemoBlazeRunner.testLogin
  (En Windows: gradlew.bat test --tests demoblaze.DemoBlazeRunner.testLogin)

Opcion D: Ejecutar con logs detallados
  $ ./gradlew test --info
  (En Windows: gradlew.bat test --info)

Opcion E: Limpiar y ejecutar nuevamente
  $ ./gradlew clean test
  (En Windows: gradlew.bat clean test)


REPORTES
--------

Despues de ejecutar las pruebas, los reportes HTML se generan en:
  target/karate-reports/karate-summary.html

Para abrir el reporte:
  1. Abre el archivo target/karate-reports/karate-summary.html en tu navegador
  2. O ejecuta (Windows PowerShell):
     Start-Process target/karate-reports/karate-summary.html

Tambien se generan:
  - target/karate-reports/karate.json (datos en JSON)
  - target/test-results/test-results.html (JUnit HTML report)


ESTRUCTURA DE PRUEBAS
---------------------

SIGNUP.feature (2 escenarios):
  1. @happy-path: Registrar un nuevo usuario
     - Datos: username unico (timestamp) + password
     - Validacion: status 200, response = { success: true }

  2. @error-path: Intentar registrar usuario duplicado
     - Datos: username existente
     - Validacion: status 200, response.success = false


LOGIN.feature (3 escenarios):
  1. @happy-path: Login exitoso
     - Datos: usuario "testuser_1726" + password "password123"
     - Validacion: status 200, success = true, userId o token presente

  2. @error-path: Password incorrecto
     - Datos: usuario correcto + password invalido
     - Validacion: status 200, success = false

  3. @error-path: Usuario no existe
     - Datos: usuario inexistente + cualquier password
     - Validacion: status 200, success = false


DATOS DE PRUEBA
---------------

USUARIO PRE-EXISTENTE (para login):
  Username: testuser_1726
  Password: password123
  Estado: Ya registrado en DemoBlaze

USUARIO DINAMICO (para signup):
  Username: testuser_<timestamp>
  Password: password123
  Estado: Se crea en cada ejecucion

Nota: Los usernames con timestamp evitan conflictos de duplicados entre ejecuciones.


TROUBLESHOOTING
---------------

Error 1: "gradle: command not found"
  Solucion: Ejecuta ./gradlew en lugar de gradle (usa el wrapper)
  $ ./gradlew test

Error 2: "java: command not found"
  Solucion: Instala Java 17+ y anade al PATH del sistema
  - Verificar: java -version
  - Si falta, descargar de https://www.oracle.com/java/technologies/downloads/

Error 3: "HTTP 401 Unauthorized" en login
  Solucion: Verifica que el usuario "testuser_1726" exista
  - Intenta registrarlo primero manualmente:
    curl -X POST https://api.demoblaze.com/signup \
         -H "Content-Type: application/json" \
         -d '{"username":"testuser_1726","password":"password123"}'

Error 4: "Connection timeout"
  Solucion: Verifica tu conexion a internet
  - Prueba: ping api.demoblaze.com
  - Si falla, los servidores de DemoBlaze podrian estar caidos

Error 5: BUILD FAILED
  Solucion: Limpia y recompila
  $ ./gradlew clean test


EJECUCION MANUAL CON CURL (Opcional)
-------------------------------------

Para verificar los endpoints antes de las pruebas automatizadas:

1. Crear usuario:
   curl -X POST https://api.demoblaze.com/signup \
     -H "Content-Type: application/json" \
     -d '{"username":"test_user_'$(date +%s)'","password":"password123"}'

2. Login (usuario existente):
   curl -X POST https://api.demoblaze.com/login \
     -H "Content-Type: application/json" \
     -d '{"username":"testuser_1726","password":"password123"}'

3. Login (password incorrecto):
   curl -X POST https://api.demoblaze.com/login \
     -H "Content-Type: application/json" \
     -d '{"username":"testuser_1726","password":"WRONG"}'


REPOSITORIO GITHUB
------------------

El codigo completo esta disponible en:
  https://github.com/bernabe.mercado/reto-automatizacion (repo principal)

O en la rama local:
  git.sofka.com.co/bernabe.mercado/reto-automatizacion


CONTACTO Y SOPORTE
------------------

Autor: Bernabe Mercado Vergara
Email: bernabe.mercado@sofka.com.co
Fecha: 2026-04-17
Version: 1.0.0

================================================================================
