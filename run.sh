#!/bin/bash
echo "========================================"
echo "  MultiGallery - Adapter Pattern Demo"
echo "========================================"

# Compilare
echo "[1/2] Compilare surse Java..."
mkdir -p out

javac -cp "libs/*" -d out src/Main/*.java
if [ $? -ne 0 ]; then
    echo "EROARE la compilare! Verifica ca ai JDK instalat."
    exit 1
fi

# Rulare
echo "[2/2] Pornire aplicatie..."
java -cp "out:libs/*" Main.Main
