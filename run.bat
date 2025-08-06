@echo off
echo Compiling and running CSSECDV application...

REM Set the project directory
set PROJECT_DIR=%~dp0

REM Compile the Java files
echo Compiling Java files...
javac -cp "%PROJECT_DIR%sqlite-jdbc-3.23.1.jar" -d "%PROJECT_DIR%build\classes" -sourcepath "%PROJECT_DIR%src" "%PROJECT_DIR%src\Controller\Main.java"

if %ERRORLEVEL% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!

REM Run the application
echo Running application...
java -cp "%PROJECT_DIR%build\classes;%PROJECT_DIR%sqlite-jdbc-3.23.1.jar" Controller.Main

pause
