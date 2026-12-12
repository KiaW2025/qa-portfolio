@echo off
echo ========================================
echo     GENERATING ALLURE REPORT
echo ========================================
echo.

echo 1. Running tests with Maven...
call C:\Maven\apache-maven-3.9.12\bin\mvn.cmd clean test

echo.
echo 2. Generating Allure report...
call C:\allure\allure-2.36.0\bin\allure.bat generate target/allure-results --clean -o allure-report

echo.
echo 3. Opening report in browser...
call C:\allure\allure-2.36.0\bin\allure.bat open allure-report

echo.
echo  Allure report generated successfully!
echo  Report: allure-report\index.html
echo.
pause