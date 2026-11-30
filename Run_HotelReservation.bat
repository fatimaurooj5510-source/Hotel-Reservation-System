@echo off
setlocal enabledelayedexpansion
title CodeAlpha Hotel Reservation System
cd /d "%~dp0"

set "JAVA_EXE="

:: 1. Check JAVA_HOME
if defined JAVA_HOME (
    if exist "%JAVA_HOME%\bin\java.exe" set "JAVA_EXE=%JAVA_HOME%\bin\java.exe"
)

:: 2. Check PATH
if not defined JAVA_EXE (
    where java >nul 2>&1
    if !errorlevel! equ 0 set "JAVA_EXE=java"
)

:: 3. Search common Windows JDK/JRE locations
if not defined JAVA_EXE (
    for %%D in (
        "%ProgramFiles%\Java"
        "%ProgramFiles%\Amazon Corretto"
        "%ProgramFiles%\Eclipse Adoptium"
        "%ProgramFiles%\Microsoft"
        "%ProgramFiles%\Zulu"
        "%ProgramFiles%\OpenJDK"
        "%ProgramFiles(x86)%\Java"
    ) do (
        if exist %%D (
            for /f "delims=" %%F in ('dir /b /s "%%~D\java.exe" 2^>nul') do (
                if not defined JAVA_EXE set "JAVA_EXE=%%F"
            )
        )
    )
)

:: 4. If Java is still missing, offer automatic installation via winget
if not defined JAVA_EXE (
    echo.
    echo [!] Java was not found on this computer.
    where winget >nul 2>&1
    if !errorlevel! equ 0 (
        set /p INSTALL_JAVA="Install Java 21 automatically now? (Y/N): "
        if /i "!INSTALL_JAVA!"=="Y" (
            echo Installing Amazon Corretto JDK 21...
            winget install Amazon.Corretto.21.JDK --silent --accept-package-agreements --accept-source-agreements
            for /f "delims=" %%F in ('dir /b /s "%ProgramFiles%\Amazon Corretto\java.exe" 2^>nul') do (
                set "JAVA_EXE=%%F"
            )
        )
    )
)

if not defined JAVA_EXE (
    echo.
    echo Please install Java 17 or higher from: https://adoptium.net/
    echo Then double-click Run_HotelReservation.bat again.
    pause
    exit /b 1
)

echo Starting CodeAlpha Hotel Reservation System...
"%JAVA_EXE%" -jar "%~dp0CodeAlpha_HotelReservationSystem.jar"
if errorlevel 1 (
    echo.
    echo [!] Application exited with an error.
    pause
)
