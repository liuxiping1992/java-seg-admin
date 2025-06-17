@echo off
setlocal

:: 配置变量 - 可根据不同应用修改
set JAVA_EXE=javaw-CallMaterial.exe
set JAR_FILE=traceability-line-3.0.16-SNAPSHOT.jar
set APP_NAME=CallMaterial

echo ............ Check and Start %APP_NAME% ............

:: 检查进程是否正在运行
tasklist /fi "imagename eq %JAVA_EXE%" 2>nul | find /i "javaw-" >nul

if %errorlevel% equ 0 (
    echo %APP_NAME% is already running.
) else (

    :: 删除logs文件夹
    if exist logs (rd /s /q logs)

    echo ...
    echo ... Start %APP_NAME% ...
    
    :: 启动服务
    start %JAVA_EXE% -jar %JAR_FILE%

    :: 等待服务启动并检查是否成功
    echo Checking %APP_NAME% startup status...
    timeout /t 5 /nobreak >nul

    :check_startup
    tasklist /fi "imagename eq %JAVA_EXE%" 2>nul | find /i "javaw-" >nul
    if %errorlevel% equ 0 (
        echo %APP_NAME% has been completely startup ...
    ) else (
        echo waiting ...
        goto check_startup
    )
)

echo ..............................................
:: pause
endlocal