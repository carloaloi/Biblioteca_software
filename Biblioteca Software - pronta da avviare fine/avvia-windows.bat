@echo off
cd /d "%~dp0"
where java >nul 2>nul
if errorlevel 1 (
  echo Java non e' installato. Scaricalo da https://adoptium.net ^(versione 21^) e riprova.
  pause
  exit /b 1
)
echo Avvio della Biblioteca Software...
echo Apri il browser su: http://localhost:8000
echo Per fermare il programma chiudi questa finestra.
start "" cmd /c "timeout /t 3 >nul & start http://localhost:8000"
java -jar biblioteca-software.jar
pause
