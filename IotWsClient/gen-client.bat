@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not defined JAVA_HOME (
  echo [提示] 请先设置 JAVA_HOME 指向 JDK 8 安装目录（本实验必须用 JDK 8，JDK 11+ 已移除 JAX-WS^）
  echo        例如在 PowerShell 里: $env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_202"
  pause
  exit /b 1
)
if not exist out mkdir out
if not exist src mkdir src
echo [1/2] 用 wsimport 依据 WSDL 生成客户端代码 ...
"%JAVA_HOME%\bin\wsimport.exe" -keep -s src -d out -encoding UTF-8 "http://localhost:8080/iot?wsdl"
if errorlevel 1 (echo [生成失败] 请先启动服务端 & pause & exit /b 1)
echo [2/2] 编译客户端代码 ...
"%JAVA_HOME%\bin\javac.exe" -encoding UTF-8 -d out -cp out "src\iot\{YourName}\*.java" "src\iot\client\*.java"
if errorlevel 1 (echo [编译失败] & pause & exit /b 1)
echo [完成] 生成并编译成功
pause