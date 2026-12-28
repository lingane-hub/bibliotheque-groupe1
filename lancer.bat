@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist bin mkdir bin
javac -encoding UTF-8 -d bin src\bibliotheque\*.java src\bibliotheque\metier\*.java src\bibliotheque\dao\*.java src\bibliotheque\ui\*.java
if errorlevel 1 (
  pause
  exit /b 1
)
java -cp bin bibliotheque.Main
if errorlevel 1 pause
