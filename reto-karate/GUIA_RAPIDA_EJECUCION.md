# 🧪 Guía Rápida de Ejecución - reto-karate

## Status Actual ✅
- **Build**: Exitoso
- **Todas las pruebas**: Pasadas (5/5)
- **Tasa de éxito**: 100%
- **Problema de `Unknown host 'github.com'`**: Resuelto (no impacta)

---

## Comandos Rápidos

### Opción 1: PowerShell Script (Recomendado)
```powershell
# Ejecutar todas las pruebas
.\run-karate-tests.ps1

# Ejecutar solo Login tests
.\run-karate-tests.ps1 -Option login

# Ejecutar solo Signup tests
.\run-karate-tests.ps1 -Option signup

# Ejecutar y abrir reporte en navegador
.\run-karate-tests.ps1 -OpenReport
```

### Opción 2: Gradle Directo
```powershell
# Todas las pruebas
.\gradlew test --tests "demoblaze.DemoBlazeRunner.testAll"

# Solo Login
.\gradlew test --tests "demoblaze.DemoBlazeRunner.testLogin"

# Solo Signup
.\gradlew test --tests "demoblaze.DemoBlazeRunner.testSignup"

# Con limpiezaprevio
.\gradlew clean test
```

### Opción 3: Gradle desde Caché Global (si hay problemas de wrapper)
```powershell
$gradle = "$env:USERPROFILE\.gradle\wrapper\dists\gradle-8.8-bin\dl7vupf4psengwqhwktix4v1\gradle-8.8\bin\gradle.bat"
& $gradle test --tests "demoblaze.DemoBlazeRunner"
```

---

## Ubicación de Reportes

Después de ejecutar las pruebas, los reportes se generan automáticamente en:

```
build/karate-reports/
├── karate-summary.html          ← Abre este en navegador (resumen general)
├── karate-timeline.html         ← Timeline visual de ejecución
├── karate-tags.html             ← Análisis por tags
├── demoblaze.auth.login.html    ← Detalle de tests de Login
├── demoblaze.auth.signup.html   ← Detalle de tests de Signup
├── karate-summary-json.txt      ← Datos en formato JSON
└── res/                          ← Recursos (CSS, JS, imágenes)
```

**Para abrir el reporte principal:**
```powershell
Start-Process ".\build\karate-reports\karate-summary.html"
```

---

## Estructura de Features

Las pruebas están organizadas en:

```
src/test/resources/demoblaze/
├── auth/
│   ├── login.feature            (3 escenarios: login válido, fallido, usuario no existe)
│   └── signup.feature           (2 escenarios: signup exitoso, validaciones)
└── [otros features por crear]
```

---

## Archivos Clave del Proyecto

| Archivo | Descripción | Estado |
|---------|-------------|--------|
| `build.gradle` | Configuración de build | ✅ Funcional |
| `settings.gradle` | Configuración de plugins | ✅ Funcional |
| `src/test/java/demoblaze/DemoBlazeRunner.java` | Runner principal (3 tests) | ✅ Funcional |
| `src/test/resources/demoblaze/auth/*.feature` | Archivos Gherkin | ✅ Funcional (5 escenarios) |
| `gradlew.bat` | Script wrapper Windows | ✅ Creado |
| `run-karate-tests.ps1` | Script PowerShell personalizado | ✅ Creado |
| `build/karate-reports/` | Reportes HTML | ✅ Generados automáticamente |

---

## Requisitos Verificados

| Requisito | Status | Detalle |
|-----------|--------|--------|
| Java 17+ | ✅ | Java 17.0.12 LTS instalado |
| Gradle 8.8 | ✅ | Disponible en caché local |
| Karate 1.4.0 | ✅ | Descargado via Maven Central |
| HTTP/REST API | ✅ | `https://api.demoblaze.com` accesible |
| Conectividad | ⚠️ | DNS corporativo limita acceso a github.com (no crítico) |

---

## Troubleshooting

### Problema: "gradlew.bat not found"
**Solución**: Usa el PowerShell script `run-karate-tests.ps1` que auto-detecta Gradle en caché.

### Problema: "Unknown host 'github.com'"
**Solución**: No impacta las pruebas (Gradle usa maven central). Si necesitas repo específicos, configura proxy en `~/.gradle/gradle.properties`.

### Problema: "BUILD FAILED"
**Solución**: 
1. Verifica Java 17+: `java -version`
2. Limpia caché: `.\gradlew clean`
3. Revisa logs en `build/reports/`

### Problema: "Connection timeout" en API tests
**Solución**: Verifica conectividad a `api.demoblaze.com`:
```powershell
Test-NetConnection api.demoblaze.com -Port 443
```

---

## Próximas Mejoras

- [ ] Agregar más escenarios al login (MFA, remember-me, etc.)
- [ ] Integrar datos dinámicos en CSV
- [ ] Crear suite de smoke tests
- [ ] Integrar en GitHub Actions / Jenkins
- [ ] Agregar métricas de performance
- [ ] Implementar data cleanup automático

---

## Referencia Rápida

```powershell
# Ver versión de Gradle
.\gradlew --version

# Ver todas las tareas disponibles
.\gradlew tasks

# Compilar sin ejecutar tests
.\gradlew build -x test

# Ejecutar con output verboso
.\gradlew test --info

# Ejecutar en paralelo (si muchos tests)
.\gradlew test --parallel
```

---

**Última actualización**: 2026-04-17  
**Responsable**: GitHub Copilot - Automation Engineer  
**Estado**: ✅ Operacional

