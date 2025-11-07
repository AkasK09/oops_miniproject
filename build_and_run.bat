@echo off
rem build_and_run.bat - compile all Java sources under src and run main.app.MainApp
setlocal enableDelayedExpansion

rem Determine javac and java executables. Prefer JAVA_HOME if set.
if defined JAVA_HOME (
  set "JAVAC=%JAVA_HOME%\bin\javac"
  set "JAVA=%JAVA_HOME%\bin\java"
) else (
  for /f "delims=" %%i in ('where javac 2^>nul') do set "JAVAC=%%i" & goto :foundjavac
  echo javac not found on PATH and JAVA_HOME is not set. Please install JDK 21 and set JAVA_HOME. & exit /b 1
)
:foundjavac
if not defined JAVA (
  for /f "delims=" %%i in ('where java 2^>nul') do set "JAVA=%%i" & goto :afterwherejava
)
:afterwherejava
if not defined JAVAC (
  echo Could not locate javac. Ensure JDK is installed and JAVA_HOME is set. & exit /b 1
)

nrem prepare output directory and sources list
if exist out rmdir /s /q out
nmd out 2>nul
del sources.txt 2>nul
nfor /r src %%f in (*.java) do @echo %%f >> sources.txt
if not exist sources.txt (
  echo No Java source files found under src\ - ensure you run this from the project root. & exit /b 1
)

nrem compile
necho Compiling Java sources with %JAVAC% ...
"%JAVAC%" -d out @sources.txt
if errorlevel 1 (
  echo Compilation failed. See output above. & exit /b 1
)

necho Running application: main.app.MainApp
"%JAVA%" -cp out main.app.MainApp
if errorlevel 1 (
  echo Application returned non-zero exit code.
)

necho Done.
endlocal
exit /b 0
