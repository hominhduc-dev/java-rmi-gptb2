@echo off
cd /d "%~dp0.."
call "%~dp0..\dung-jdk8.bat" || (pause & exit /b 1)
if not exist classes mkdir classes

javac -d classes src\PhuongTrinhBac2.java || (echo [LOI] Bien dich that bai & pause & exit /b 1)

echo [OK] Da bien dich: classes\PhuongTrinhBac2.class
pause
