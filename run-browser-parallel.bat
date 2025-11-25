@echo off
echo ==================================================
echo Flipkart Selenium Tests - Parallel Execution
echo ==================================================

echo Starting Chrome tests...
start cmd /k mvn clean test -DsuiteXmlFile=testng.xml -Dbrowser=chrome

echo Starting Firefox tests...
start cmd /k mvn clean test -DsuiteXmlFile=testng.xml -Dbrowser=firefox

echo Starting Edge tests...
start cmd /k mvn clean test -DsuiteXmlFile=testng.xml -Dbrowser=edge

echo ==================================================
echo All tests started in parallel!
echo ==================================================
pause
