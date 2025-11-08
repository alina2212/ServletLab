@echo off
REM ==========================
REM Jakarta EE Docker launcher
REM ==========================

REM Переходим в корень проекта
cd /d %~dp0

REM Собираем Docker образ
echo Building Docker image...
docker build -t number-servlet .

REM Проверяем, есть ли старый контейнер и останавливаем его
FOR /F "tokens=*" %%i IN ('docker ps -a -q --filter "name=number-servlet-container"') DO docker rm -f %%i

echo Running Docker container...
docker run -d --name number-servlet-container -p 8085:8080 --env-file .env number-servlet

echo Docker container started.
echo Open http://localhost:8085/ in your browser

pause
