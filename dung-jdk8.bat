@echo off
set JAVA8=
for /d %%d in ("C:\Program Files\Eclipse Adoptium\jdk-8*") do set JAVA8=%%d
for /d %%d in ("C:\Program Files\Java\jdk1.8*") do set JAVA8=%%d

if "%JAVA8%"=="" (
    echo [LOI] Khong tim thay JDK 8 tren may.
    echo Cai bang lenh:
    echo     winget install EclipseAdoptium.Temurin.8.JDK
    exit /b 1
)

set JAVA_HOME=%JAVA8%
set PATH=%JAVA8%\bin;%PATH%

echo ============================================================
echo  Da chuyen cua so CMD nay sang JDK 8
echo  JAVA_HOME = %JAVA_HOME%
echo ============================================================
javac -version
java -version
echo.
echo Bay gio co the chay: javac / rmic / rmiregistry / java
echo.
