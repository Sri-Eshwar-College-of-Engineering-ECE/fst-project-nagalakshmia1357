@echo off
echo ========================================
echo   Starting Rental Management Backend
echo ========================================
set PATH=%PATH%;C:\Maven\apache-maven-3.9.6\bin
cd /d "C:\Users\Admin\Rental _Management\backend"
mvn spring-boot:run
pause
