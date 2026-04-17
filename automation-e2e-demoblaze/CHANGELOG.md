# Changelog - Automatización E2E DemoBlaze

## v1.0.0 - Migración de Maven a Gradle

### Cambios Principales

#### Build Tool
- ❌ **Eliminado**: `pom.xml` (Maven)
- ✅ **Agregado**: `build.gradle` (Gradle 8.1+)
- ✅ **Agregado**: `settings.gradle` (configuración de proyecto)
- ✅ **Agregado**: Gradle Wrapper (`gradlew`, `gradlew.bat`)

#### Directorios
- ✅ `gradle/wrapper/` - Gradle Wrapper files
- ❌ `target/` (Maven) → ✅ `build/` (Gradle)
- Reportes: `build/reports/serenity/` (antes `target/site/serenity/`)

#### Comandos

| Maven | Gradle |
|-------|--------|
| `mvn clean install` | `./gradlew build` |
| `mvn clean verify` | `./gradlew test` |
| `mvn serenity:aggregate` | Automático en `build/reports/serenity/` |
| `mvn clean` | `./gradlew clean` |

#### Dependencias
Todas las dependencias (Serenity BDD, Cucumber, Selenium, JUnit 5) están configuradas en `build.gradle`:
- Serenity 3.9.8
- Cucumber 7.14.0
- Selenium 4.15.0
- JUnit 5.9.3
- Lombok 1.18.30

#### Tasks Personalizados (Gradle)
- `./gradlew testE2E` - Ejecuta pruebas E2E
- `./gradlew testByTag` - Ejecuta pruebas por tag (ej: `-Ptags="critico"`)
- `./gradlew generateSerenityReport` - Genera reportes

#### Documentación
- ✅ README.txt actualizado con comandos Gradle
- ✅ conclusiones.txt actualizado con comandos Gradle
- ✅ QUICKSTART.md creado para guía rápida
- ✅ .github/specs/demoblaze-e2e-purchase-flow.spec.md actualizada

#### .gitignore
Actualizado para incluir directorios específicos de Gradle:
- `.gradle/`
- `build/`

### Ventajas de Gradle vs Maven

1. **Más Rápido**: Gradle es notablemente más rápido que Maven en compilación
2. **Sintaxis Groovy**: DSL más legible y flexible
3. **Tasks Personalizados**: Más fácil crear tasks específicos
4. **Gradle Wrapper**: Facilita que otros desarrolladores no tengan que instalar Gradle
5. **Mejor Soporte para Testing**: Integración más directa con Cucumber

### Cómo Migrar

Si ya tenías un proyecto con Maven:

```bash
# Eliminar archivos de Maven
rm pom.xml

# Usar el nuevo Gradle
./gradlew test
```

### Estado de Compatibilidad

- ✅ Serenity BDD 3.9.8 + Gradle compatible
- ✅ Cucumber 7.14.0 + Gradle compatible
- ✅ WebDriver Manager automático
- ✅ Reportes HTML generados automáticamente

### Próximas Mejoras

- [ ] Agregar task para ejecutar pruebas en paralelo
- [ ] Configurar Gradle enfoque en caché remoto (para CI/CD)
- [ ] Agregar plugin de cobertura de código

---

**Fecha**: 2026-04-16  
**Versión**: 1.0.0  
**Build Tool**: Gradle 8.1+
