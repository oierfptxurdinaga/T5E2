@echo off
title CyberZone.Launcher
cls

:: Establece la carpeta del .bat como directorio de trabajo
cd /d "%~dp0"

java -Xmx128m -jar CyberZone.jar

if %errorLevel% neq 0 (
    echo.
    echo [ERROR] CyberZone.jar ez da ondo exekutatu.
    goto FIN
)



:FIN
pause
