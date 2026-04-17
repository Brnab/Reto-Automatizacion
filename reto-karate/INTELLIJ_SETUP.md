# Guía de Configuración para IntelliJ IDEA

## Requisitos Previos

- **JDK 17+** instalado y configurado
- **IntelliJ IDEA** Community o Ultimate Edition (2022.1+)
- **Gradle** (opcional - el wrapper lo descargará automáticamente)

---

## Apertura del Proyecto en IntelliJ IDEA

### Opción 1: Abrir como Proyecto Gradle

1. **Abre IntelliJ IDEA**
2. **File** → **Open**
3. Navega a la carpeta `reto-karate`
4. Haz clic en **Open**
5. IntelliJ reconocerá automáticamente que es un proyecto Gradle
6. Aparecerá un diálogo pidiendo cargar el modelo Gradle → Haz clic en **Load Gradle Project**

### Opción 2: Clonar desde Repositorio

```bash
git clone https://git.sofka.com.co/bernabe.mercado/reto-automatizacion.git
cd reto-automatizacion/reto-karate
```

Luego abre como se describe en la Opción 1.

---

## Configuración de la Estructura del Proyecto

Una vez abierto el proyecto, IntelliJ debe reconocer automáticamente:

```
reto-karate/
├── src/
│   ├── main/java/       ← Código fuente (vacío para este proyecto)
│   └── test/
│       ├── java/        ← Test runners (Java)
│       └── resources/   ← Feature files (Karate) + config
├── gradle/              ← Gradle wrapper
├── build.gradle         ← Configuración de dependencias
├── settings.gradle      ← Configuración raíz del proyecto
└── gradle.properties    ← Propiedades de versiones
```

### Marcar directorios correctamente (si es necesario)

Si IntelliJ no reconoce automáticamente, marca manualmente:

1. **src/test/java** → Right-click → **Mark Directory as** → **Test Sources Root**
2. **src/test/resources** → Right-click → **Mark Directory as** → **Test Resources Root**
3. **src/main** (si existe) → Right-click → **Mark Directory as** → **Sources Root**

---

## Ejecución de Pruebas en IntelliJ

### Opción 1: Ejecutar desde Gradle (recomendado)

1. **View** → **Tool Windows** → **Gradle**
2. En el panel Gradle, expande:
   ```
   reto-karate
   └── Tasks
       └── verification
           └── test
   ```
3. **Double-click en `test`** para ejecutar todas las pruebas

### Opción 2: Ejecutar desde el Editor

1. Abre el archivo `src/test/java/demoblaze/DemoBlazeRunner.java`
2. Haz clic derecho en la clase
3. **Run 'DemoBlazeRunner'** o **Debug 'DemoBlazeRunner'**

### Opción 3: Ejecutar desde Línea de Comandos (en IntelliJ Terminal)

1. **View** → **Tool Windows** → **Terminal**
2. Ejecuta uno de estos comandos:

```bash
# Ejecutar todas las pruebas
./gradlew clean test

# Ejecutar solo signup
./gradlew clean test --tests "demoblaze.DemoBlazeRunner"

# Ejecutar con reporte detallado
./gradlew clean test --info
```

### Opción 4: Ejecutar Escenarios Específicos

1. Abre el archivo `.feature` (ej: `src/test/resources/demoblaze/auth/signup.feature`)
2. Haz clic izquierdo al lado del número de línea donde aparece un icono de triángulo
3. **Run** o **Debug**

---

## Interpretación de Resultados

### En el panel Gradle

Después de ejecutar, verás:
- ✅ **Tests passed** — Cantidad de tests exitosos
- ❌ **Tests failed** — Cantidad de tests fallidos
- ⏱️ **Duration** — Tiempo total de ejecución

### Acceder a Reportes

Los reportes se generan automáticamente en:

```
build/
├── test-results/        ← Resultados XML de JUnit
│   └── test/
│       └── TEST-*.xml
└── reports/             ← Reportes HTML (si está configurado)
    └── tests/test/
        └── index.html
```

**Para ver el reporte HTML:**
1. Navega a `build/reports/tests/test/index.html`
2. Haz clic derecho → **Open in Browser**

---

## Configuración Adicional (Opcional)

### 1. SDK de Java

Si IntelliJ no detecta Java 17 automáticamente:

1. **File** → **Project Structure**
2. **Project**
3. En **SDK**, selecciona o agrega **Java 17**
4. En **Language Level**, selecciona **17**
5. Haz clic en **Apply** → **OK**

### 2. Gradle Configuración

Si experimentas problemas con Gradle:

1. **File** → **Settings** → **Build, Execution, Deployment** → **Gradle**
2. **Gradle JVM**: Asegúrate de que use Java 17
3. **Use Gradle from**: Selecciona **gradle-wrapper.properties**
4. Haz clic en **Apply** → **OK**

### 3. Velocidad de Compilación

Para acelerar la compilación:

1. **File** → **Settings** → **Build, Execution, Deployment** → **Compiler**
2. Habilita **Compile independent modules in parallel**
3. Sube el número de workers a **4** o más

---

## Solución de Problemas

### Problema: "No Gradle at..."

**Solución:**
```bash
# Regénera el gradle wrapper
gradle wrapper --gradle-version 8.8
```

Luego recarga el proyecto en IntelliJ.

### Problema: "SDK Java not found"

**Solución:**
1. Descarga JDK 17 LTS desde oracle.com
2. En IntelliJ: **File** → **Project Structure** → **Add JDK**
3. Selecciona la carpeta de instalación del JDK

### Problema: Tests no aparecen en el editor

**Solución:**
1. **File** → **Invalidate Caches** → **Invalidate and Restart**
2. Espera a que IntelliJ reinicie y reindexe el proyecto

### Problema: El puerto 5432 o 8080 está en uso

**Solución:**
- Este proyecto no requiere puertos locales (solo conecta a https://api.demoblaze.com)
- Si hay conflictos, ejecuta desde la línea de comandos sin IDE

---

## Extensiones Recomendadas para IntelliJ

Para mejor soporte de Karate y Gherkin:

1. **Gherkin** (Built-in) — Syntax highlighting para `.feature`
2. **Cucumber for Java** (JetBrains) — Integración Cucumber/Gherkin
3. **Karate** (Avis) — Soporte nativo para Karate (busca en Plugin Marketplace)

Para instalar:
1. **File** → **Settings** → **Plugins**
2. **Marketplace**
3. Busca el plugin y haz clic en **Install**
4. Reinicia IntelliJ

---

## Ejecución Rápida

### Atajo de Teclado

Una vez que tengas abierto el proyecto:

- `Ctrl+Shift+F10` (Windows/Linux) — Ejecuta la clase/test actual
- `Ctrl+Shift+D` (Windows/Linux) — Ejecuta en modo Debug
- `Ctrl+K` — Abre Git commit (para versionado)

---

## Próximos Pasos

1. ✅ Abre el proyecto en IntelliJ
2. ✅ Espera a que se indexe (verás progreso en la parte inferior)
3. ✅ Ejecuta un test (`View` → `Gradle` → `Tasks` → `verification` → `test`)
4. ✅ Revisa los resultados en el panel Gradle o en el navegador (reporte HTML)

---

## Documentación Oficial

- [IntelliJ IDEA + Gradle](https://www.jetbrains.com/help/idea/gradle.html)
- [Apache Karate](https://github.com/intuit/karate)
- [JUnit 5](https://junit.org/junit5/docs/current/user-guide/)

---

**¿Preguntas o problemas?** Revisa `README.txt` para más detalles del proyecto.
