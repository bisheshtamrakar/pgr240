@echo off
call mvn clean package
if %ERRORLEVEL% neq 0 (
    echo Build failed!
    pause
    exit /b 1
)
copy /Y "target\SpringMvcHelloWorld.war" "D:\Downloads\apache-tomcat-11.0.18\apache-tomcat-11.0.18\webapps\SpringMvcHelloWorld.war"
echo Deploy successful!
pause