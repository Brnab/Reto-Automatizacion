# Quick Start - Guía Rápida

## Instalación y Ejecución en 3 pasos

### 1. Verificar Java está instalado
```bash
java -version
# Debe ser Java 11+
```

### 2. Ejecutar todas las pruebas
```bash
./gradlew test
```

### 3. Abrir el reporte
```bash
# macOS
open build/reports/serenity/index.html

# Windows
start build\reports\serenity\index.html

# Linux
xdg-open build/reports/serenity/index.html
```

---

## Comandos Útiles

| Comando | Descripción |
|---------|------------|
| `./gradlew test` | Ejecutar todas las pruebas E2E |
| `./gradlew clean` | Limpiar archivos compilados |
| `./gradlew --version` | Ver versión de Gradle |
| `./gradlew testE2E` | Task personalizado para E2E |
| `./gradlew dependencies` | Ver dependencias del proyecto |
| `./gradlew test --info` | Ejecución con información detallada |

---

## Estructura de Carpetas

```
automation-e2e-demoblaze/
├── src/test/java/com/demoblaze/
│   ├── stepdefinitions/  → Mapeo de pasos Gherkin
│   ├── tasks/            → Acciones del usuario
│   ├── questions/        → Validaciones
│   ├── pages/            → Page Objects con localizadores
│   └── runners/          → Ejecutores de pruebas
├── src/test/resources/
│   ├── features/         → Archivos Gherkin (.feature)
│   └── serenity.properties
├── build.gradle          → Configuración Gradle
├── gradlew              → Wrapper Gradle (ejecutable)
└── gradlew.bat          → Wrapper Gradle (Windows)
```

---

## Flujo Único E2E

El proyecto implementa **UN ÚNICO ESCENARIO** que cubre el flujo completo de compra:

1. ✅ Agregar 2 productos al carrito
2. ✅ Visualizar el carrito
3. ✅ Completar formulario de compra
4. ✅ Obtener confirmación y validar

Todo en una sola ejecución. Duración aproximada: 3-5 minutos.

---

## Soporte

- 📖 Ver [README.txt](README.txt) para documentación completa
- 📝 Ver [conclusiones.txt](conclusiones.txt) para hallazgos y recomendaciones
- 📋 Ver `.github/specs/demoblaze-e2e-purchase-flow.spec.md` para detalles técnicos
