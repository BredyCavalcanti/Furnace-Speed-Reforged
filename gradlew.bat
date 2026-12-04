@echo off
setlocal EnableExtensions
set "GRADLE_VERSION=8.8"
set "BOOT_DIR=%~dp0.gradle-bootstrap"
set "GRADLE_HOME=%BOOT_DIR%\gradle-%GRADLE_VERSION%"
set "ZIP=%BOOT_DIR%\gradle-%GRADLE_VERSION%-bin.zip"

if not exist "%GRADLE_HOME%\bin\gradle.bat" (
  echo [Infinite Use] Gradle %GRADLE_VERSION% not found. Downloading it once...
  if not exist "%BOOT_DIR%" mkdir "%BOOT_DIR%"
  powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest -UseBasicParsing 'https://services.gradle.org/distributions/gradle-%GRADLE_VERSION%-bin.zip' -OutFile '%ZIP%'; Expand-Archive -Path '%ZIP%' -DestinationPath '%BOOT_DIR%' -Force"
  if errorlevel 1 (
    echo.
    echo Failed to download/extract Gradle. Check your internet connection and try again.
    exit /b 1
  )
)

call "%GRADLE_HOME%\bin\gradle.bat" %*
exit /b %ERRORLEVEL%
