@echo off

echo Compiling mod...
call mvn clean package

setlocal

:: routes config
set "ORIGEN=target\roll-1.1.0.jar"
set "DESTINO_CARPETA=D:\server\Servidor-hytale\Server\mods"
set "DESTINO_ARCHIVO=%DESTINO_CARPETA%\roll-1.1.0.jar"

echo Moving the compiled jar to server...

:: Verify compiled jar existence
if not exist "%ORIGEN%" (
    echo [ERROR] cant find compiled jar in %ORIGEN%
    pause
    exit /b 1
)

:: move to server mod folder and overwrite
move /Y "%ORIGEN%" "%DESTINO_ARCHIVO%"

if %ERRORLEVEL% EQU 0 (
    echo [OK] moved mod to server mod folder: %DESTINO_CARPETA%
) else (
    echo [ERROR] Something goes wrong
)

pause