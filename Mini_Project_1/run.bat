@echo off
if "%1"=="inner" goto run

start "" wt --size 52,30 -d "%~dp0." cmd /c run.bat inner
exit

:run
java Hangman.java
pause