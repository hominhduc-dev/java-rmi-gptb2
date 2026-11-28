@echo off
cd /d "%~dp0.."
call "%~dp0..\dung-jdk8.bat" || (pause & exit /b 1)
if not exist classes mkdir classes

javac -d classes -sourcepath src src\Server.java src\PhuongTrinhBac2Impl.java || (echo [LOI] Bien dich that bai & pause & exit /b 1)
rmic -vcompat -classpath classes -d classes PhuongTrinhBac2Impl || (echo [LOI] rmic that bai & pause & exit /b 1)

echo Mo rmiregistry 1099 o cua so moi...
start "rmiregistry 1099" /d "%~dp0..\classes" cmd /k "rmiregistry 1099"
timeout /t 2 /nobreak >nul

cd classes
java Server
pause
