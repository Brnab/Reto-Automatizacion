@echo off
REM Script de ejecucion rapida para pruebas Karate - DemoBlaze
REM Uso: run-tests.bat [opcion]
REM       run-tests.bat all     (ejecuta todas las pruebas)
REM       run-tests.bat signup  (ejecuta solo signup)
REM       run-tests.bat login   (ejecuta solo login)

setlocal enabledelayedexpansion

echo.
echo ================================================================================
echo RETO KARATE - PRUEBAS API DEMOBLAZE
echo ================================================================================
echo.

REM Verificar Java
java -version >nul 2>&1
if errorlevel 1 (
    echo ERROR: Java no encontrado. Instala Java 17+ antes de continuar.
    pause
    exit /b 1
)

REM Detectar opcion
set OPTION=%1
if "%OPTION%"=="" set OPTION=all

echo Opcion seleccionada: %OPTION%
echo.

REM Ejecutar Gradle segun opcion
if "%OPTION%"=="all" (
    echo Ejecutando TODAS las pruebas (signup + login)...
    echo.
    call gradlew.bat clean test
) else if "%OPTION%"=="signup" (
    echo Ejecutando solo pruebas de SIGNUP...
    echo.
    call gradlew.bat clean test --tests demoblaze.DemoBlazeRunner.testSignup
) else if "%OPTION%"=="login" (
    echo Ejecutando solo pruebas de LOGIN...
    echo.
    call gradlew.bat clean test --tests demoblaze.DemoBlazeRunner.testLogin
) else (
    echo Opcion invalida: %OPTION%
    echo Uso: run-tests.bat [all^|signup^|login]
    pause
    exit /b 1
)

REM Verificar resultado
if errorlevel 1 (
    echo.
    echo ================================================================================
    echo BUILD FALLIDO
    echo ================================================================================
    pause
    exit /b 1
)

echo.
echo ================================================================================
echo BUILD EXITOSO
echo ================================================================================
echo.

REM Abrir reporte HTML
if exist "target\karate-reports\karate-summary.html" (
    echo Abriendo reporte HTML...
    start target\karate-reports\karate-summary.html
) else (
    echo Nota: El reporte HTML no se genero en la ubicacion esperada.
)

echo.
echo Archivos generados:
echo  - Reportes: target\karate-reports\
echo  - Logs: target\logs\karate-tests.log
echo.

pause
