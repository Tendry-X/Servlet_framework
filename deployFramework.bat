@echo off
REM ============================================
REM CONFIGURATION DES VARIABLES
REM ============================================
set SRC_DIR=src\java
set BUILD_DIR=build
set LIB_DIR=lib
set JAR_NAME=framework.jar

REM ============================================
REM Nettoyage du build
REM ============================================
if exist "%BUILD_DIR%" rmdir /s /q "%BUILD_DIR%"
mkdir "%BUILD_DIR%"

REM ============================================
REM Créer la liste des fichiers source
REM ============================================
dir /b /s "%SRC_DIR%\org\framework\*.java" > sources.txt

REM ============================================
REM Compilation des fichiers Java
REM ============================================
echo Compilation des fichiers Java...
javac -cp ".;%LIB_DIR%\*" -d "%BUILD_DIR%" @sources.txt

if errorlevel 1 (
    echo Erreur : compilation échouée !
    del sources.txt
    pause
    exit /b
)

del sources.txt

REM ============================================
REM Création du JAR
REM ============================================
echo Création de %JAR_NAME%...
pushd "%BUILD_DIR%"
jar -cvf "..\%JAR_NAME%" * >nul
popd

echo Compilation et creation du JAR réussies !
pause
