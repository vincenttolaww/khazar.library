@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -d out tasks\task-7\*.java
if errorlevel 1 (pause & exit /b 1)
echo 1 Student List
echo 2 Average
echo 3 Phone Book
echo 4 Word Counter
echo 5 Warehouse
echo 6 Bank Account
choice /c 123456 /n /m "Program secin: "
if errorlevel 6 java -cp out Task6 & goto end
if errorlevel 5 java -cp out Task5 & goto end
if errorlevel 4 java -cp out Task4 & goto end
if errorlevel 3 java -cp out Task3 & goto end
if errorlevel 2 java -cp out Task2 & goto end
if errorlevel 1 java -cp out Task1
:end
pause
