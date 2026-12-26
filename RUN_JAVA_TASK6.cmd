@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -d out tasks\task-6\java-exercises\*.java
if errorlevel 1 (pause & exit /b 1)
echo 2 Password checker
echo 3 Guessing game
echo 4 Receipt
echo 5 Text statistics
echo 6 Prime factors
echo 7 Student averages
echo 8 Rock-paper-scissors
choice /c 2345678 /n /m "Program secin: "
if errorlevel 7 java -cp out Task8 & goto end
if errorlevel 6 java -cp out Task7 & goto end
if errorlevel 5 java -cp out Task6 & goto end
if errorlevel 4 java -cp out Task5 & goto end
if errorlevel 3 java -cp out Task4 & goto end
if errorlevel 2 java -cp out Task3 & goto end
if errorlevel 1 java -cp out Task2
:end
pause
