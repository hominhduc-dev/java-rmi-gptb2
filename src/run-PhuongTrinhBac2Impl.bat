@echo off
cd /d "%~dp0.."
call "%~dp0..\dung-jdk8.bat" || (pause & exit /b 1)
if not exist classes mkdir classes

javac -d classes -sourcepath src src\PhuongTrinhBac2Impl.java || (echo [LOI] Bien dich that bai & pause & exit /b 1)

rmic -vcompat -classpath classes -d classes PhuongTrinhBac2Impl || (echo [LOI] rmic that bai & pause & exit /b 1)

echo.
echo [OK] Cac file da sinh:
dir /b classes\PhuongTrinhBac2Impl*.class
pause
