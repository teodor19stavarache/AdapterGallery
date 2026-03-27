@echo off
echo ========================================
echo   MultiGallery - Adapter Pattern Demo
echo ========================================

REM Compilare
echo [1/2] Compilare surse Java...
if not exist out mkdir out

javac -cp "libs/*" -d out src/Main/*.java
if %errorlevel% neq 0 (
    echo EROARE la compilare! Verifica ca ai JDK instalat.
    pause
    exit /b 1
)

REM Rulare
echo [2/2] Pornire aplicatie...
java -cp "out;libs/*" Main.Main

pause
