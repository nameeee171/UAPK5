@echo off
cd /d "%~dp0"
javac -encoding UTF-8 -d out -sourcepath src src\Main.java && java -cp out Main
pause
