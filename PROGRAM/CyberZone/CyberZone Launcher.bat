@echo off
title CyberZone.Launcher
cls

:: Establece la carpeta del .bat como directorio de trabajo
cd /d "%~dp0"

javac src\Main\Main.java

if %errorLevel% neq 0 (
    echo.
    echo [ERROR] CyberZone.exe ez da ondo exekutatu.
    goto FIN
)

java -Xmx128m -cp src\Main\Main.java

:FIN
pause
