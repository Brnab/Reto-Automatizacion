# Script de ejecucion rapida para pruebas Karate - DemoBlaze
# Uso: .\run-tests.ps1 [opcion]
#      .\run-tests.ps1 -Option all     (ejecuta todas las pruebas)
#      .\run-tests.ps1 -Option signup  (ejecuta solo signup)
#      .\run-tests.ps1 -Option login   (ejecuta solo login)

param(
    [string]$Option = "all",
    [switch]$OpenReport = $true
)

Write-Host ""
Write-Host "================================================================================" -ForegroundColor Cyan
Write-Host "RETO KARATE - PRUEBAS API DEMOBLAZE" -ForegroundColor Cyan
Write-Host "================================================================================" -ForegroundColor Cyan
Write-Host ""

# Verificar Java
try {
    java -version 2>&1 | Out-Null
} catch {
    Write-Host "ERROR: Java no encontrado. Instala Java 17+ antes de continuar." -ForegroundColor Red
    Read-Host "Presiona Enter para salir"
    exit 1
}

Write-Host "Opcion seleccionada: $Option" -ForegroundColor Yellow
Write-Host ""

# Ejecutar Gradle segun opcion
$GradleCmd = ".\gradlew.bat"

switch ($Option.ToLower()) {
    "all" {
        Write-Host "Ejecutando TODAS las pruebas (signup + login)..." -ForegroundColor Green
        Write-Host ""
        & $GradleCmd clean test
    }
    "signup" {
        Write-Host "Ejecutando solo pruebas de SIGNUP..." -ForegroundColor Green
        Write-Host ""
        & $GradleCmd clean test --tests demoblaze.DemoBlazeRunner.testSignup
    }
    "login" {
        Write-Host "Ejecutando solo pruebas de LOGIN..." -ForegroundColor Green
        Write-Host ""
        & $GradleCmd clean test --tests demoblaze.DemoBlazeRunner.testLogin
    }
    default {
        Write-Host "Opcion invalida: $Option" -ForegroundColor Red
        Write-Host "Uso: .\run-tests.ps1 -Option [all|signup|login]" -ForegroundColor Yellow
        exit 1
    }
}

# Verificar resultado
if ($LASTEXITCODE -ne 0) {
    Write-Host ""
    Write-Host "================================================================================" -ForegroundColor Red
    Write-Host "BUILD FALLIDO" -ForegroundColor Red
    Write-Host "================================================================================" -ForegroundColor Red
    Read-Host "Presiona Enter para salir"
    exit 1
}

Write-Host ""
Write-Host "================================================================================" -ForegroundColor Green
Write-Host "BUILD EXITOSO" -ForegroundColor Green
Write-Host "================================================================================" -ForegroundColor Green
Write-Host ""

# Abrir reporte HTML
if ($OpenReport) {
    if (Test-Path "target\karate-reports\karate-summary.html") {
        Write-Host "Abriendo reporte HTML..." -ForegroundColor Green
        Start-Process "target\karate-reports\karate-summary.html"
    } else {
        Write-Host "Nota: El reporte HTML no se genero en la ubicacion esperada." -ForegroundColor Yellow
    }
}

Write-Host ""
Write-Host "Archivos generados:" -ForegroundColor Green
Write-Host "  - Reportes: target\karate-reports\" -ForegroundColor Green
Write-Host "  - Logs: target\logs\karate-tests.log" -ForegroundColor Green
Write-Host ""

Read-Host "Presiona Enter para salir"
