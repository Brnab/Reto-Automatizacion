# 🚀 EJEMPLOS PRÁCTICOS - Copiar y Pegar

## 1️⃣ EJECUTAR SOLO LOGIN (La Forma Más Rápida)

```powershell
cd "C:\Users\bernabe.mercado\Documents\Reto\WEB\asd-main\reto-karate"
.\run-karate-tests-v2.ps1 -Feature login
```

**Resultado esperado:**
```
✅ PRUEBAS COMPLETADAS EXITOSAMENTE
3 escenarios de login ejecutados
Reportes disponibles en: .\build\karate-reports\
```

---

## 2️⃣ EJECUTAR SOLO SIGNUP

```powershell
cd "C:\Users\bernabe.mercado\Documents\Reto\WEB\asd-main\reto-karate"
.\run-karate-tests-v2.ps1 -Feature signup
```

---

## 3️⃣ EJECUTAR TODO Y ABRIR REPORTE EN NAVEGADOR

```powershell
cd "C:\Users\bernabe.mercado\Documents\Reto\WEB\asd-main\reto-karate"
.\run-karate-tests-v2.ps1 -Feature all -OpenReport
```

**Esto:**
1. ✅ Ejecuta los 5 escenarios (login + signup)
2. ✅ Genera reportes HTML automáticamente
3. ✅ Abre `karate-summary.html` en tu navegador predeterminado

---

## 4️⃣ EJECUTAR CON GRADLE DIRECTO (Sin Script)

```powershell
cd "C:\Users\bernabe.mercado\Documents\Reto\WEB\asd-main\reto-karate"

# SOLO LOGIN
.\gradlew test --tests "demoblaze.LoginRunner"

# SOLO SIGNUP
.\gradlew test --tests "demoblaze.SignupRunner"

# TODO
.\gradlew test
```

---

## 5️⃣ EJECUTAR DESDE INTELLIJ IDEA

1. Abre el proyecto en IntelliJ
2. Navega a:
   ```
   src/test/java/demoblaze/LoginRunner.java
   ```
3. Click derecho → **Run 'LoginRunner'**
4. ✅ Se ejecuta en el IDE con output en tiempo real

---

## 6️⃣ CREAR ALIAS EN PowerShell (Opcional - Para Comodidad)

Agrega esto a tu profile de PowerShell:

```powershell
# Abre PowerShell como administrador
notepad $PROFILE

# Pega esto al final:
function kt {
    $Feature = $args[0] -or "all"
    $OpenReport = $args -contains "-OpenReport"
    if ($OpenReport) {
        .\run-karate-tests-v2.ps1 -Feature $Feature -OpenReport
    } else {
        .\run-karate-tests-v2.ps1 -Feature $Feature
    }
}

# Guarda y cierra PowerShell

# Ahora en futuros PowerShell:
# Simplemente escribe:
kt login
kt signup
kt all -OpenReport
```

---

## 7️⃣ EJECUTAR EN BATCH (cmd.exe) - Alternativa a PowerShell

```batch
cd C:\Users\bernabe.mercado\Documents\Reto\WEB\asd-main\reto-karate
gradlew test --tests "demoblaze.LoginRunner"
```

---

## 8️⃣ EJECUTAR EN GITHUB ACTIONS (CI/CD)

```yaml
# .github/workflows/karate-tests.yml

name: Karate Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: windows-latest
    steps:
      - uses: actions/checkout@v2
      
      - name: Set up Java
        uses: actions/setup-java@v2
        with:
          java-version: '17'
      
      - name: Run Login Tests
        run: |
          cd reto-karate
          .\gradlew test --tests "demoblaze.LoginRunner"
      
      - name: Run Signup Tests
        run: |
          cd reto-karate
          .\gradlew test --tests "demoblaze.SignupRunner"
      
      - name: Upload Reports
        if: always()
        uses: actions/upload-artifact@v2
        with:
          name: karate-reports
          path: reto-karate/build/karate-reports/
```

---

## 9️⃣ SCRIPT BATCH PARA WINDOWS (Alternativa a PowerShell)

Crea archivo `run-tests.bat`:

```batch
@echo off
setlocal enabledelayedexpansion

if "%1"=="" (
    set FEATURE=all
) else (
    set FEATURE=%1
)

echo Ejecutando feature: %FEATURE%
.\gradlew test --tests "demoblaze.%FEATURE:all=DemoBlazeRunner%Runner"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✅ PRUEBAS COMPLETADAS EXITOSAMENTE
    echo Reportes en: build\karate-reports\
    if /i "%2"=="report" (
        start build\karate-reports\karate-summary.html
    )
) else (
    echo.
    echo ❌ ERROR EN LA EJECUCIÓN
    exit /b %ERRORLEVEL%
)
```

Uso:
```batch
run-tests login
run-tests signup report
run-tests all report
```

---

## 🔟 EJECUTAR CON PARÁMETROS DE GRADLE AVANZADOS

```powershell
# Ejecutar con output verboso
.\gradlew test --tests "demoblaze.LoginRunner" --info

# Ejecutar con modo debug
.\gradlew test --tests "demoblaze.LoginRunner" --debug

# Ejecutar sin cachés
.\gradlew clean test --tests "demoblaze.LoginRunner"

# Ejecutar con gradle daemon desactivado
.\gradlew test --tests "demoblaze.LoginRunner" --no-daemon

# Ejecutar con menos memoria (si tienes problemas)
.\gradlew test --tests "demoblaze.LoginRunner" -Xmx512m
```

---

## 1️⃣1️⃣ VER REPORTES DESPUÉS DE EJECUTAR

```powershell
# Opción 1: Abrir reporte principal
Start-Process ".\build\karate-reports\karate-summary.html"

# Opción 2: Abrir timeline
Start-Process ".\build\karate-reports\karate-timeline.html"

# Opción 3: Abrir reporte de login específicamente
Start-Process ".\build\karate-reports\demoblaze.auth.login.html"
```

---

## 1️⃣2️⃣ VERIFICAR QUE TODO ESTÁ BIEN ANTES DE EJECUTAR

```powershell
# Verificar Java está instalado
java -version

# Verificar Gradle wrapper
.\gradlew --version

# Compilar sin ejecutar tests (verifica errores de sintaxis)
.\gradlew compileTestJava

# Listar todos los tests disponibles
.\gradlew tasks
```

---

## 🎯 RESUMEN DE COMANDOS ESENCIALES

```powershell
# ❤️ MÁS USADO - Una línea, uno feature
.\run-karate-tests-v2.ps1 -Feature login -OpenReport

# 🔥 RÁPIDO - Sin abrir navegador
.\run-karate-tests-v2.ps1 -Feature login

# 🏆 PROFESIONAL - Gradle directo
.\gradlew test --tests "demoblaze.LoginRunner"

# ✨ LIMPIO - Todo en un comando
.\gradlew clean test --tests "demoblaze.SignupRunner"
```

---

## 🆘 SI ALGO FALLA

```powershell
# 1. Asegúrate de estar en el directorio correcto
cd C:\Users\bernabe.mercado\Documents\Reto\WEB\asd-main\reto-karate

# 2. Limpia cachés
.\gradlew clean

# 3. Recompila
.\gradlew compileTestJava

# 4. Intenta de nuevo
.\gradlew test --tests "demoblaze.LoginRunner"

# 5. Si aún falla, revisa logs
.\gradlew test --tests "demoblaze.LoginRunner" --info
```

---

**¡Listo! Elige un ejemplo y cópialo en tu PowerShell. ¡Va a funcionar! 🚀**

