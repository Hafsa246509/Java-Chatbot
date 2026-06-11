@echo off
echo Building Rule-Based Chatbot...
if not exist "target\classes" mkdir "target\classes"

set JAVA_HOME=C:\Program Files\Java\jdk-26.0.1
set JAVAC=%JAVA_HOME%\bin\javac
set JAVA=%JAVA_HOME%\bin\java

for /r "src\main\java" %%f in (*.java) do set SOURCES=!SOURCES! "%%f"
setlocal enabledelayedexpansion
set FILES=
for /r "src\main\java" %%f in (*.java) do set FILES=!FILES! "%%f"

"%JAVAC%" -encoding UTF-8 -d "target\classes" -sourcepath "src\main\java" %FILES%
if errorlevel 1 (
    echo Compilation failed.
    exit /b 1
)

xcopy /Y /Q "src\main\resources\*" "target\classes\" >nul
echo Starting chatbot...
"%JAVA%" -cp "target\classes" com.chatbot.Main
