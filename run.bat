@echo off
cd /d "%~dp0"
if not exist backend\out mkdir backend\out
javac -d backend\out backend\core\*.java backend\logs\*.java backend\server\*.java && java -cp backend\out Main
pause
