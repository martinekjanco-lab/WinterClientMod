@echo off
setlocal
where java >nul 2>nul || (
  echo Java was not found. Install a Java 21 JDK first.
  pause
  exit /b 1
)
where gradle >nul 2>nul || (
  echo Gradle was not found. Install Gradle 8.14 or newer, then reopen this window.
  pause
  exit /b 1
)
gradle build
if errorlevel 1 (
  echo Build failed. Copy the full error output when asking for help.
  pause
  exit /b 1
)
echo.
echo Build finished. Look in build\libs\ for the remapped JAR (not the -dev JAR).
pause
