@echo off
chcp 65001 >nul
title 服务端 ServerMain - iot.{YourName} (IotWsServer)
color 07
cd /d "%~dp0"
if not defined JAVA_HOME (
  echo [提示] 请先设置 JAVA_HOME 指向 JDK 8 安装目录（本实验必须用 JDK 8，JDK 11+ 已移除 JAX-WS^）
  echo        例如在 PowerShell 里: $env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_202"
  pause
  exit /b 1
)
"%JAVA_HOME%\bin\java.exe" -Dfile.encoding=UTF-8 -cp out iot.{YourName}.ServerMain
echo.
echo [服务端已退出] 按任意键关闭窗口
pause >nul