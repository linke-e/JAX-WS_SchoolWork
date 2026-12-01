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
"%JAVA_HOME%\bin\javac.exe" -encoding UTF-8 -d out "src\iot\{YourName}\*.java"
if errorlevel 1 (echo [编译失败] & pause & exit /b 1)
echo [编译成功] class 输出目录: %~dp0out
pause