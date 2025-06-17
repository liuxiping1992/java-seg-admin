@echo off
setlocal

:: 配置变量 - 可根据不同应用修改
set JAVA_EXE=javaw-ECOServer.exe
set JAR_FILE=eco-service-1.0.6-RELEASE.jar
set APP_NAME=ECOServer

echo ............Run %APP_NAME%............

:: 关闭之前的进程
echo ...
echo ... Stop %APP_NAME% ...
taskkill /f /im %JAVA_EXE% >nul 2>&1
if %errorlevel% equ 0 (
    
    :: 等待并检查进程是否真正关闭
    echo Checking %APP_NAME% closure status...
    :check_process
    tasklist /fi "imagename eq %JAVA_EXE%" 2>nul | find /i "javaw-" >nul
    if %errorlevel% equ 0 (
        :: 继续等待, 进程仍在运行 ...
        echo waiting ...
        timeout /t 2 /nobreak >nul
        goto check_process
    )
    :: 进程已完全关闭 ...
    echo %APP_NAME% has been completely closed ...
) else (
    echo no running %APP_NAME% process found
)

echo ...
echo ... Start %APP_NAME% ...
start %JAVA_EXE% -jar %JAR_FILE%

:: 等待服务启动并检查是否成功
echo Checking %APP_NAME% startup status...
timeout /t 3 /nobreak >nul

:check_startup
tasklist /fi "imagename eq %JAVA_EXE%" 2>nul | find /i "javaw-" >nul
if %errorlevel% equ 0 (
    echo %APP_NAME% has been completely startup ...
) else (
    echo waiting ...
    goto check_startup
)

echo ...
echo ..............................................
endlocal