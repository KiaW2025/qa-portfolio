# SonarQube Static Analysis Demo

This QA project documents a Windows workflow for analyzing Java source with SonarScanner CLI, reviewing the results in SonarQube Community Build, and viewing inline findings in VS Code.

## Repository structure

| Path | Purpose |
| --- | --- |
| `src/Hello.java` | Java examples with intentional issues for static analysis. |
| `sonar-project.properties.example` | Shareable scanner configuration. It sets the project key to `sonarqube-sample`, scans `src/`, and declares Java 17 source and UTF-8 encoding. |


## How the analysis was implemented

This uses SonarQube Community Build 26.6.0 and SonarScanner CLI 8.0.1.6346 on Windows. Its setup calls for JDK 21.0.9 or higher for the SonarQube server. The Java 17 setting in the project template describes the source being analyzed.

1. Start the local SonarQube server using `StartSonar.bat` from its Windows distribution. Wait for the server to become operational.
2. Add the SonarScanner CLI `bin` directory to your PATH. Run `sonar-scanner -v` to check the installation.
3. For a fresh checkout, copy `sonar-project.properties.example` to `sonar-project.properties` in the project root. Keep your existing local configuration if that file already exists. Check that `sonar.host.url` points to your server. Configure scanner authentication locally using `SONAR_TOKEN` if needed.
4. Run `sonar-scanner` from the project root. After the analysis is processed, open `sonarqube-sample` in SonarQube and review **Overview**, **Issues**, and **Measures**.
5. To review inline findings, install **SonarQube for IDE** in VS Code, connect it to the local server, and bind the workspace to `sonarqube-sample`.



- **Scanner execution.** The run ended with `EXECUTION SUCCESS`.
- **IDE findings.** The Java example contained deliberate issues, including an unused local variable, a potential division by zero, and a class outside a named package.
- **Dashboard results.** The captured dashboard shows a **Passed** Quality Gate with an analysis warning and lists a maintainability issue about moving `Hello.java` into a named package. 

The findings above come from the original exercise. A fresh scan analyzes the restored Java example using the existing scanner configuration. The findings and Quality Gate status depend on the server's active rules and criteria.

SonarQube analyzes the source without running it. If you run the Java example directly, it prints `Hello World!` and then throws an `ArithmeticException` because it divides by zero.

