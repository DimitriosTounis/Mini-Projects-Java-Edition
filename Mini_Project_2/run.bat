@echo off
if "%1"=="inner" goto run

where wt >nul 2>nul
if %errorlevel%==0 (
    start "" wt --size 46,17 -d "%~dp0." cmd /c run.bat inner
    exit
)

mode con: cols=46 lines=17

:run
cd /d "%~dp0"
java TicTacToe.java
pause