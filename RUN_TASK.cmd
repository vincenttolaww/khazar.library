@echo off
setlocal
cd /d "%~dp0"
:menu
cls
echo ==========================================
echo          NURAY TASK RUNNER
echo ==========================================
echo 1 - Task 1 HTML
echo 2 - Task 2 HTML
echo 3 - Task 3 HTML/CSS
echo 4 - Task 4 HTML/CSS
echo 5 - Task 5 Java
echo 6 - Task 6 Java
echo 7 - Task 7 Java
echo 8 - Task 8 Spring Boot + Docker
echo 0 - Exit
echo.
choice /c 123456780 /n /m "Task secin: "
if errorlevel 9 goto :eof
if errorlevel 8 goto task8
if errorlevel 7 goto task7
if errorlevel 6 goto task6
if errorlevel 5 goto task5
if errorlevel 4 goto task4
if errorlevel 3 goto task3
if errorlevel 2 goto task2
if errorlevel 1 goto task1
:task1
start "Task 1" "%~dp0tasks\task-1\index.html"
goto finish
:task2
start "Task 2" "%~dp0tasks\task-2\index.html"
goto finish
:task3
start "Task 3" "%~dp0tasks\task-3\index.html"
goto finish
:task4
start "Task 4 Coffee" "%~dp0tasks\task-4\coffee-house.html"
start "Task 4 Box Model" "%~dp0tasks\task-4\box-model.html"
goto finish
:task5
if not exist out mkdir out
javac -d out tasks\task-5\Task5.java
if errorlevel 1 goto error
java -cp out Task5
goto finish
:task6
if not exist out mkdir out
javac -d out tasks\task-6\Task6.java
if errorlevel 1 goto error
java -cp out Task6
goto finish
:task7
if not exist out mkdir out
javac -d out tasks\task-7\*.java
if errorlevel 1 goto error
java -cp out Task1
goto finish
:task8
docker compose -f docker-compose.yml up --build
goto finish
:error
echo Java tapilmadi veya kompilyasiya xetasi oldu.
:finish
echo.
pause
goto menu
