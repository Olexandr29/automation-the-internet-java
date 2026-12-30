[![pages-build-deployment](https://github.com/Olexandr29/automation-the-internet-java/actions/workflows/pages/pages-build-deployment/badge.svg)](https://github.com/Olexandr29/automation-the-internet-java/actions/workflows/pages/pages-build-deployment)

[![Run Java tests on Linux](https://github.com/Olexandr29/automation-the-internet-java/actions/workflows/firstWorkflow.yml/badge.svg)](https://github.com/Olexandr29/automation-the-internet-java/actions/workflows/firstWorkflow.yml)

# Java UI Test Automation Framework for the Internet

## Project Purpose
This repository is part of a multi-language UI test automation project built around the same application.

The goal of the repository is to strengthen Java programming skills and gain practical experience automating web applications that contain standard UI elements that are commonly used across most web apps and across different business domains.

The application under test (AUT) is: https://the-internet.herokuapp.com/.

Additionally, this project provides an opportunity to:
- Apply practical experience with Selenium WebDriver, GitHub Actions, and Allure reporting that was gained in previous JavaScript and Python projects.
- Broaden automation quality assurance (AQA) experience out of the [eCommerce](https://github.com/Olexandr29/eCommerce) project and domain in general.
- Expand my AQA tech stack and broaden the range of projects I am qualified to work on.

Working with Java also provides valuable experience with a strongly statically typed language that differs significantly from JavaScript and Python. 

___

## Tech Stack

- Java
- Selenium WebDriver
- TestNG
- Maven
- GitHub Actions
- Allure Report
___

## Project Structure

```text
automation-the-internet-java
├───.github
│   └───workflows
├───src
│   ├───main
│   │   ├───java
│   │   │   └───pages
│   │   └───resources
│   └───test
│       ├───java
│       │   ├───testData
│       │   └───tests
│       └───resources
├───testng
│   ├───smoke.xml
│   ├───regression.xml
│   └─── ...
├───pom.xml
└───README.md
```

___

## Run Tests
<details><summary> <b> Test Configuration</b> </summary>
The project execution settings are defined in the `pom.xml` file and configuration properties files.

The following parameters are configured:

- `Java 21` – Java version.
- `TestNG 7.12.0` – test framework.
- `Maven Surefire 3.2.2` – test execution plugin.
- `Allure 2.32.0` – test reporting framework.
- `smoke` and `regression` – Maven profiles for running specific test groups.
- `RetryAnalyzer` with `MAX_RETRY_COUNT = 2` – class that automatically retries failed tests with specified amount - up to 2 times.
- `RetryAnnotationTransformer` – class that automatically assigns the retry analyzer to eligible test methods.
- `ScreenshotListener` – class that captures screenshots on test failures and attaches them to Allure reports.

The application base URL is defined in config.properties, while the Allure results directory is configured in allure.properties:
- base.url – defines the base URL of the application under test.
- allure.results.directory – defines the directory for storing Allure test results (target/allure-results).

These settings can be modified in the corresponding configuration files.

</details>

<details><summary> <b> 1) Remotely </b> </summary>

Tests run via GitHub Actions. [The workflow](https://github.com/Olexandr29/automation-the-internet-java/blob/main/.github/workflows/firstWorkflow.yml) is triggered automatically on:
- push
- pull request
- a schedule basis(on the first day of each month)
- and also can be triggered manually.
Changes to Markdown, PNG, JPG files and the docs/ directory are ignored for push and pull request triggers.

The workflow automatically performs the following operations:

Sets up Java 21 (Temurin).

Restores Maven dependencies from the cache.

Executes automated tests using Maven.

Adds environment information to the Allure results.

Restores test execution history from the previous Allure report.

Generates a new Allure report.

Publishes the report to GitHub Pages, preserving execution history.

The Allure report is available on the project's GitHub Pages:
[View Allure Report](https://olexandr29.github.io/automation-the-internet-java/)

</details>

<details><summary> <b>2) Locally</b> </summary>
<details><summary>A) For running all tests</summary>

-  Use the following command:
```
mvn clean test
```
The project configuration includes automatic reruns for failed tests. Each failed test can be rerun up to 2 times.
The test results are stored in `target/allure-results/` and contain the information required to generate an Allure report.

- For generating and opening Allure report use:
```
allure generate target\allure-results -o allure-report --clean
allure open target\allure-report
```
Alternatively, to generate and open the report in one command:
```
allure serve target/allure-results
```
The project includes a PowerShell script that automates test execution and Allure report generation.

- Run the following command from the project root directory:
```
.\scripts\generate-allure-report.ps1
```
The script performs the following operations:
- Executes all tests using Maven.
- Adds environment and executor information to the Allure results.
- Restores test execution history from the previous report, if available.
- Generates a new Allure report.
- Opens the generated report in a browser.

The script generates the Allure report in the `target/allure-report/` directory and preserves test execution history between runs.

Note: The Allure report is generated even if some tests fail, allowing failed test results to be reviewed.

</details>

<details><summary> B) For running one or several tests</summary>

- run specific test use next command:
```
mvn clean test -Dtest=SpecificTestName
```
- run several tests:

```
mvn clean test -Dtest=SpecificTestName1,SpecificTestName2
```

- run specific test class(test suite):
```
mvn clean test -Dtest="SpecificTestClassName"
```

- run several test suites:

```
mvn clean test -Dtest="SpecificTestClassName1, SpecificTestClassName2"
```

- run Smoke tests:

```
mvn clean test -Psmoke
```

- run Regression tests:

```
mvn clean test -Pregression
```

For this purpose, tests are assigned to specific TestNG groups (e.g. @Test(groups = "smoke")) and selected through the corresponding TestNG XML suite files.
Additional Maven and Allure options can be used with the commands above when required.

Additional information:

All commands must be executed from the project root directory.

The -Dtest parameter allows selecting specific test classes or methods instead of executing the configured TestNG XML suite.

Smoke and Regression profiles use their respective TestNG XML files to select tests by group.

Previous test results are cleared by mvn clean test before each execution.

The generated Allure results are stored in target/allure-results/.

The generated HTML report is stored in target/allure-report/.

</details>


</details>

**This repository is continuously improved with new automation scenarios and framework enhancements.**