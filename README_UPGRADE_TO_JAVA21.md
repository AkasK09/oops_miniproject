Upgrade to Java 21 (LTS)

This project doesn't appear to use Maven or Gradle (no pom.xml or build.gradle found). The automated Java upgrade tool is not available in this environment, so follow these manual steps to move the project to Java 21.

Prerequisites
- Download and install a JDK 21 distribution (Eclipse Adoptium Temurin, Oracle JDK 21, or another vendor).
  - Adoptium: https://adoptium.net/releases.html?variant=openjdk21
  - Oracle JDK: https://www.oracle.com/java/technologies/downloads/

Windows: set JAVA_HOME and update PATH (cmd.exe)
1. Open an elevated cmd.exe (or regular if you prefer to set user environment variables).
2. Set JAVA_HOME (temporary for current session):

```cmd
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.0.***
set PATH=%JAVA_HOME%\bin;%PATH%
```

3. Verify:

```cmd
java -version
javac -version
```

You should see Java 21 in the output.

Compile & run (project has plain src/ layout)
1. From the project root (this README is in the root), run the helper script `build_and_run.bat` to compile all .java files under `src` and run the main class `main.app.MainApp`.

If you prefer to compile manually:

```cmd
rem create a sources list then compile
for /r src %%f in (*.java) do @echo %%f >> sources.txt
"%JAVA_HOME%\bin\javac" -d out @sources.txt
"%JAVA_HOME%\bin\java" -cp out main.app.MainApp
```

Common follow-ups after upgrading to JDK 21
- If code uses removed or deprecated APIs, compilation will fail; fix imports and APIs as needed.
- If you plan to adopt a build system (recommended), add a `pom.xml` (Maven) or `build.gradle` (Gradle) to manage the JDK and dependencies.
- Update IDE project SDK to JDK 21 (Eclipse/IntelliJ/VS Code Java setup).

What I can help with next
- Create a Gradle or Maven build (pom.xml or build.gradle) so you can set Java compatibility and automate builds/tests.
- Run a local build/test if you install JDK 21 and tell me the path (or let me create a script to detect it).
- Apply code fixes for compilation errors after you try compiling with Java 21.

Notes
- The automated Copilot "upgrade" tool was unavailable for this environment (requires a paid plan). I created these manual steps and a helper script to continue.
