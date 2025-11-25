@echo off
echo ==================================================
echo Flipkart Selenium Tests - Sequential Execution
echo ==================================================

:: Sequential Execution
echo Running tests on Chrome...
mvn clean test -DsuiteXmlFile=testng.xml -Dbrowser=chrome
echo Chrome execution completed!
echo.

echo Running tests on Firefox...
mvn clean test -DsuiteXmlFile=testng.xml -Dbrowser=firefox
echo Firefox execution completed!
echo.

echo Running tests on Edge...
mvn clean test -DsuiteXmlFile=testng.xml -Dbrowser=edge
echo Edge execution completed!
echo.

echo ==================================================
echo Sequential Execution Finished!
echo ==================================================
pause

:: Uncomment the lines below if you want Parallel Execution
:: echo ==================================================
:: echo Flipkart Selenium Tests - Parallel Execution
:: echo ==================================================
:: start mvn clean test -DsuiteXmlFile=testng.xml -Dbrowser=chrome
:: start mvn clean test -DsuiteXmlFile=testng.xml -Dbrowser=firefox
:: start mvn clean test -DsuiteXmlFile=testng.xml -Dbrowser=edge
:: echo ==================================================
:: echo Parallel Execution Started (3 browsers)
:: echo ==================================================
