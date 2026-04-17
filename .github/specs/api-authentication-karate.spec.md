---
id: SPEC-002
status: APPROVED
feature: api-authentication-karate
created: 2026-04-17
updated: 2026-04-17
author: spec-generator
version: "1.0"
related-specs: []
---

# Spec: Pruebas API REST — Signup & Login (Karate)

> **Estado:** `DRAFT` → aprobar con `status: APPROVED` antes de iniciar implementación.
> **Ciclo de vida:** DRAFT → APPROVED → IN_PROGRESS → IMPLEMENTED → DEPRECATED
> **Framework:** Karate (no Serenity BDD — este es un proyecto de pruebas de API, no E2E UI)

---

## 1. REQUERIMIENTOS

### Descripción
Automatizar pruebas funcionales de los endpoints de autenticación (`/signup` y `/login`) de la API pública **DemoBlaze** usando **Karate**. Se cubrirán escenarios de registro, duplicado, login exitoso y login fallido para validar comportamiento, códigos HTTP y estructura de respuestas.

### Requerimiento de Negocio
**Fuente:** EJERCICIO 2 (Reto Automatización)

La página https://www.demoblaze.com/ proporciona funcionalidad de registro (signup) y login. Se debe crear una suite de pruebas automatizadas para los servicios REST:
- **Signup:** `https://api.demoblaze.com/signup`
- **Login:** `https://api.demoblaze.com/login`

Casos de prueba requeridos:
1. Crear un nuevo usuario en signup
2. Intentar crear un usuario ya existente (validar error)
3. Login con usuario y password correcto
4. Login con usuario y password incorrecto (validar error)

**Entregables:**
- Suite de pruebas completa en Karate
- README.txt con instrucciones paso a paso
- conclusiones.txt con hallazgos
- Reportes HTML de ejecución

---

### Historias de Usuario

#### HU-01: Registrar un nuevo usuario en DemoBlaze

```
Como:        Usuario del sitio DemoBlaze
Quiero:      Crear una nueva cuenta mediante el endpoint /signup
Para:        Acceder a las funcionalidades de la plataforma

Prioridad:   Alta
Estimación:  S
Dependencias: Ninguna
Capa:        Backend (API) — pruebas
```

**Criterios de Aceptación — HU-01**

**Happy Path**
```gherkin
CRITERIO-1.1: Registrar usuario con datos válidos y únicos
  Dado que:  el endpoint /signup está disponible
  Cuando:    envío una petición POST con username único y password válidos
  Entonces:  recibo respuesta 200 OK
             con estructura { success: true } o { userId: <número> }
             y el usuario queda registrado en el sistema
```

**Error Path**
```gherkin
CRITERIO-1.2: Intentar registrar usuario duplicado
  Dado que:  un usuario ya existe con username "existing_user"
  Cuando:    envío una petición POST con ese mismo username
  Entonces:  recibo respuesta 400 Bad Request o 409 Conflict
             con mensaje de error indicando el usuario ya existe
```

---

#### HU-02: Autenticarse en DemoBlaze con credenciales válidas

```
Como:        Usuario registrado en DemoBlaze
Quiero:      Iniciar sesión con mis credenciales (username + password)
Para:        Acceder a funcionalidades autenticadas (carrito, compras, etc.)

Prioridad:   Alta
Estimación:  S
Dependencias: HU-01 (necesita usuario existente)
Capa:        Backend (API) — pruebas
```

**Criterios de Aceptación — HU-02**

**Happy Path**
```gherkin
CRITERIO-2.1: Login exitoso con credenciales válidas
  Dado que:  un usuario está registrado con username "test_user" y password "password123"
  Cuando:    envío una petición POST a /login con credenciales correctas
  Entonces:  recibo respuesta 200 OK
             con estructura { success: true, userId: <número> } o token
             y la sesión se establece correctamente
```

**Error Path**
```gherkin
CRITERIO-2.2: Login fallido con password incorrecto
  Dado que:  un usuario existe con credenciales válidas
  Cuando:    envío una petición POST a /login con password incorrecto
  Entonces:  recibo respuesta 200 o 401 Unauthorized
             con estructura { success: false } o mensaje de error
             y no se establece sesión
```

**Edge Case**
```gherkin
CRITERIO-2.3: Login con usuario no existente
  Dado que:  no existe un usuario con username "nonexistent_user"
  Cuando:    envío una petición POST a /login con ese usuario
  Entonces:  recibo respuesta 200 o 401
             con { success: false } o mensaje "User does not exist"
```

---

### Reglas de Negocio

1. **Validación de Username**: El campo username es obligatorio, no puede estar vacío.
2. **Validación de Password**: El campo password es obligatorio, no puede estar vacío.
3. **Unicidad de Usuario**: No puede existir dos usuarios con el mismo username en el sistema.
4. **Estructura de Respuesta**: Todas las respuestas JSON deben incluir un campo `success` (boolean) o `error` (string).
5. **Códigos HTTP**: 
   - 200 OK para operaciones exitosas (incluso si `success: false` en el body)
   - 400 Bad Request para datos inválidos (campos faltantes, formato incorrecto)
   - 409 Conflict para duplicados (usuario ya existe)
6. **No requiere autenticación previa**: Los endpoints `/signup` y `/login` son públicos.

---

## 2. DISEÑO

### Endpoints de API

#### POST /signup

- **URL Base**: `https://api.demoblaze.com`
- **Descripción**: Registra un nuevo usuario en el sistema
- **Auth requerida**: No
- **Request Body**:
  ```json
  {
    "username": "string (obligatorio, único)",
    "password": "string (obligatorio)"
  }
  ```
- **Response 200 — Success**:
  ```json
  {
    "success": true
  }
  ```
  O alternativo:
  ```json
  {
    "userId": 12345,
    "username": "string"
  }
  ```
- **Response 200 — Duplicate** (estructura esperada):
  ```json
  {
    "success": false,
    "error": "User already exists"
  }
  ```
  O status 409:
  ```json
  {
    "message": "This user already exist."
  }
  ```
- **Response 400 — Bad Request**:
  ```json
  {
    "error": "Missing required fields: username, password"
  }
  ```

---

#### POST /login

- **URL Base**: `https://api.demoblaze.com`
- **Descripción**: Autentica un usuario y retorna token/sesión
- **Auth requerida**: No
- **Request Body**:
  ```json
  {
    "username": "string (obligatorio)",
    "password": "string (obligatorio)"
  }
  ```
- **Response 200 — Success**:
  ```json
  {
    "success": true,
    "userId": 12345
  }
  ```
  O con token:
  ```json
  {
    "token": "jwt_or_session_token",
    "userId": 12345
  }
  ```
- **Response 200 — Failure** (credenciales inválidas):
  ```json
  {
    "success": false,
    "error": "Wrong password" o "User does not exist"
  }
  ```
- **Response 401 — Unauthorized** (alternativa):
  ```json
  {
    "message": "Wrong password."
  }
  ```

---

### Flujo de Datos — Ciclo de Vida de un Test

```
┌─────────────────────────────────────────────────────────────┐
│ 1. Preparación: Generar username único (timestamp + random)  │
├─────────────────────────────────────────────────────────────┤
│ 2. Signup: POST /signup con (username, password)             │
│    → Assert status 200                                       │
│    → Assert { success: true } o userId presente             │
├─────────────────────────────────────────────────────────────┤
│ 3. Login: POST /login con (username, password) creadas      │
│    → Assert status 200                                       │
│    → Assert { success: true } o token presente              │
├─────────────────────────────────────────────────────────────┤
│ 4. Error Case: POST /signup con mismo username (duplicado)  │
│    → Assert status 200 o 409                                 │
│    → Assert { success: false } o error message              │
├─────────────────────────────────────────────────────────────┤
│ 5. Error Case: POST /login con password incorrecto          │
│    → Assert status 200 o 401                                 │
│    → Assert { success: false } o error message              │
└─────────────────────────────────────────────────────────────┘
```

---

### Diseño de Pruebas — Karate Feature Files

#### Estructura de Proyecto Karate

```
reto-karate/
├── build.gradle              (dependencias: karate, junit, maven-surefire)
├── README.txt                (instrucciones de ejecución)
├── conclusiones.txt          (hallazgos y análisis)
├── src/test/java/
│   └── demoblaze/
│       ├── DemoBlazeSuite.java       (test suite runner)
│       ├── DemoBlazeRunner.java      (Karate test runner)
│       └── karate-config.js          (configuración global Karate)
├── src/test/resources/
│   └── demoblaze/
│       ├── auth/
│       │   ├── signup.feature         (HU-01: casos signup)
│       │   ├── login.feature          (HU-02: casos login)
│       │   └── shared.feature         (pasos comunes)
│       └── data/
│           └── usuarios.json          (data de prueba)
└── target/
    └── surefire-reports/
        └── karate-reports.html        (reporte HTML)
```

#### signup.feature

```gherkin
# language: es
@E2E @API @karate @sprint01
Característica: Registro de Usuarios en DemoBlaze

  @happy-path @critico
  Escenario: Registrar un nuevo usuario con credenciales válidas
    Dado que el usuario "testuser_" + timestamp no existe
    Cuando envío POST a /signup con usuario y password válidos
    Entonces recibo respuesta 200
    Y la respuesta contiene { success: true }

  @error-path @duplicado
  Escenario: Intentar registrar un usuario que ya existe
    Dado que el usuario "existing_user" ya está registrado
    Cuando intento registrar el mismo usuario "existing_user"
    Entonces recibo respuesta 200 o 409
    Y la respuesta contiene { success: false } o error "already exists"
```

#### login.feature

```gherkin
# language: es
@E2E @API @karate @sprint01
Característica: Autenticación de Usuarios en DemoBlaze

  @happy-path @critico
  Escenario: Login exitoso con credenciales válidas
    Dado que el usuario "testuser_1" existe con password "password123"
    Cuando envío POST a /login con usuario "testuser_1" y password "password123"
    Entonces recibo respuesta 200
    Y la respuesta contiene { success: true }
    Y la respuesta contiene userId o token

  @error-path @password-incorrecto
  Escenario: Login fallido con password incorrecto
    Dado que el usuario "testuser_1" existe
    Cuando envío POST a /login con usuario "testuser_1" y password "WRONGPASSWORD"
    Entonces recibo respuesta 200 o 401
    Y la respuesta contiene { success: false }
    O la respuesta contiene error "Wrong password"

  @error-path @usuario-inexistente
  Escenario: Login con usuario que no existe
    Dado que el usuario "nonexistent_user" NO existe
    Cuando envío POST a /login con "nonexistent_user" y cualquier password
    Entonces recibo respuesta 200 o 401
    Y la respuesta contiene { success: false }
```

---

### Configuración Karate

#### karate-config.js
```javascript
function fn() {
  var config = {
    baseUrl: 'https://api.demoblaze.com',
    contentType: 'application/json',
    maxRetries: 2,
    connectTimeout: 5000,
    readTimeout: 10000
  };
  return config;
}
```

#### Datos de Prueba (usuarios.json)
```json
{
  "usuarios": [
    {
      "username": "testuser_1",
      "password": "password123",
      "estado": "existente"
    },
    {
      "username": "testuser_2",
      "password": "securepass456",
      "estado": "existente"
    }
  ]
}
```

---

## 3. LISTA DE TAREAS

> Checklist para la implementación. Marcar cada ítem (`[x]`) al completar.

### Preparación del Proyecto

- [ ] Crear directorio `/reto-karate` en la raíz del repositorio
- [ ] Inicializar `build.gradle` con dependencias Karate, JUnit, Maven Surefire
- [ ] Crear estructura de directorios: `src/test/java/demoblaze/`, `src/test/resources/demoblaze/`
- [ ] Configurar `gradle.properties` con versión Karate `1.4.0` (mínimo)

### Implementación — Karate

#### Feature Files
- [ ] Crear `src/test/resources/demoblaze/auth/signup.feature` con 2 escenarios
  - [ ] Escenario happy-path: crear usuario único
  - [ ] Escenario error-path: usuario duplicado
- [ ] Crear `src/test/resources/demoblaze/auth/login.feature` con 3 escenarios
  - [ ] Escenario happy-path: login correcto
  - [ ] Escenario error-path: password incorrecto
  - [ ] Escenario error-path: usuario no existe
- [ ] Crear `src/test/resources/demoblaze/auth/shared.feature` con pasos comunes
  - [ ] Paso: generar username único con timestamp
  - [ ] Paso: validar estructura de respuesta JSON

#### Test Runners
- [ ] Crear `src/test/java/demoblaze/DemoBlazeRunner.java` (Karate test runner)
- [ ] Crear `src/test/java/demoblaze/DemoBlazeSuite.java` (JUnit 5 suite)
- [ ] Configurar `@SelectClasses` o `@SelectPackages` para incluir runners

#### Configuración
- [ ] Crear `src/test/resources/karate-config.js` con baseUrl y timeouts
- [ ] Crear `src/test/resources/demoblaze/data/usuarios.json` con usuarios de prueba
- [ ] Crear `src/test/resources/logback-test.xml` con configuración de logs

### Tests e Integración

#### Pruebas en Local
- [ ] Ejecutar `gradle test` y validar todos los escenarios pasan
- [ ] Validar reportes HTML generados en `target/surefire-reports/`
- [ ] Capturar timestamps y respuestas exactas en logs

#### Validación de Respuestas
- [ ] Validar estructura JSON de `/signup` (success, userId, error)
- [ ] Validar estructura JSON de `/login` (success, userId, token, error)
- [ ] Validar códigos HTTP: 200 OK, 400 Bad Request, 409 Conflict, 401 Unauthorized
- [ ] Capturar ejemplos reales de respuestas para el análisis

### Documentación

#### README.txt
- [ ] Instrucción 1: Requisitos (Java 17+, Gradle 8.8)
- [ ] Instrucción 2: Clonar repositorio
- [ ] Instrucción 3: Ejecutar `gradle test` desde directorio `/reto-karate`
- [ ] Instrucción 4: Abrir reporte HTML en `target/surefire-reports/index.html`
- [ ] Instrucción 5: Estructura de directorios (features, runners, config)

#### conclusiones.txt
- [ ] Análisis 1: Comportamiento real de los endpoints (/signup, /login)
- [ ] Análisis 2: Códigos HTTP observados y si coinciden con RESTful standards
- [ ] Análisis 3: Estructura de respuestas JSON (coherencia, campos presentes)
- [ ] Análisis 4: Casos de error: ¿gestión adecuada? ¿Mensajes claros?
- [ ] Análisis 5: Seguridad: ¿Las credenciales viajan seguras? (HTTPS)
- [ ] Análisis 6: Limitaciones encontradas (rate limiting, validaciones débiles, etc.)
- [ ] Análisis 7: Hallazgos de bugs o inconsistencias (si las hay)

### Control de Calidad

- [ ] Verificar cobertura mínima: 4/4 escenarios automatizados
- [ ] Verificar que todos los escenarios pasen/fallen correctamente
- [ ] Verificar que los logs capturen request/response completos
- [ ] Ejecutar pruebas 2 veces para validar estabilidad
- [ ] Generar artefactos (reportes, screenshots, logs) en `/target`

### Publicación

- [ ] Crear repositorio GitHub público: `github.com/[usuario]/reto-automatizacion`
- [ ] Subir código completo (`src/`, `build.gradle`, `.gitignore`)
- [ ] Subir `README.txt` y `conclusiones.txt` en raíz
- [ ] Subir reporte HTML de una ejecución exitosa (referencia)
- [ ] Confirmar que repositorio es **público y cloneable**

---

## 4. NOTAS TÉCNICAS

### Diferencia entre EJERCICIO 1 y EJERCICIO 2

| Aspecto | EJERCICIO 1 | EJERCICIO 2 |
|--------|-----------|-----------|
| **Tipo** | End-to-End (E2E) UI | API REST |
| **Framework** | Serenity BDD + Screenplay | Karate |
| **Lenguaje de Tests** | Gherkin (Cucumber) | Gherkin (Karate nativo) |
| **Qué se testa** | Flujo de usuario en navegador | Endpoints HTTP backend |
| **Interacciones** | Clicks, inputs, navegación | POST/GET con JSON |
| **Stack** | Java 17 + Gradle + Screenplay | Java 17 + Gradle + Karate |

### Ventajas de Karate

✅ **Gherkin nativo**: No requiere Java programación; los steps se escriben directamente en `.feature`
✅ **Assertions integradas**: Validación de JSON sin necesidad de bibliotecas extras
✅ **Generación de datos**: Soporte para funciones como `timestamp()`, `random()`
✅ **Reportes automáticos**: HTML + JSON nativamente
✅ **Rápido**: Sin overhead de WebDriver; puras peticiones HTTP

### Configuración del Repositorio

El proyecto Karate puede coexistir en el mismo repositorio principal bajo una carpeta separada:

```
asd-main/
├── automation-e2e-demoblaze/    (EJERCICIO 1 — Serenity BDD)
├── reto-karate/                 (EJERCICIO 2 — Karate API)
├── .github/
│   ├── specs/
│   │   ├── flujo-compra-demoblaze.spec.md
│   │   └── api-authentication-karate.spec.md   ← ESTE
│   └── requirements/
└── README.md
```

Alternativamente, puede ser un repositorio GitHub público **separado** (más limpio):
- `github.com/[usuario]/reto-automatizacion` → EJERCICIO 1 (actual)
- `github.com/[usuario]/reto-karate-api` → EJERCICIO 2 (nuevo)

### Recomendación Final

**Se recomienda crear un repositorio GitHub separado** (`reto-karate-api` o similar) para mantener claridad y facilidad de reproducción. Los criterios de aceptación del EJERCICIO 2 indican "un repositorio GitHub público", lo que sugiere proyectos independientes.

---
