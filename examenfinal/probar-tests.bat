@echo off
cd /d %~dp0
mvn test -DargLine=-Dnet.bytebuddy.experimental=true
pause
