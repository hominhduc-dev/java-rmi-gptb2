@echo off
cd /d "%~dp0.."
call "%~dp0..\dung-jdk8.bat" || (pause & exit /b 1)
if not exist classes mkdir classes

javac -d classes -sourcepath src src\Client.java || (echo [LOI] Bien dich that bai & pause & exit /b 1)

cd classes
java Client %*
pause
