# OrangeHRM Test Automation Framework

A Selenium WebDriver-based test automation framework built with Java, following the Page Object Model (POM) design pattern and TestNG for test orchestration. Targets the OrangeHRM demo application for end-to-end UI testing.

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Build Tool | Maven |
| Test Framework | TestNG 7.9 |
| Browser Automation | Selenium WebDriver 4.46 |
| Design Pattern | Page Object Model (POM) |

## Project Structure

```
src/
 main/java/com/jerish/
  core/             # Framework infrastructure
   Config.java       - Centralized configuration management
   DriverFactory.java - Browser instantiation and lifecycle
   JsUtil.java       - JavaScript execution utilities
   ScreenshotUtil.java - Failure screenshot capture
  pages/            # Page Objects
   Page.java         - Page contract (interface)
   BasePage.java     - Abstract base with shared wait logic
   LoginPage.java
   DashboardPage.java
   SideMenuPage.java
   ProfileDropdownPage.java
 main/resources/
   config.properties  - Default configuration
   qa.properties      - QA environment overrides
   prod.properties    - Production environment overrides
 test/java/com/jerish/tests/
   BaseTest.java      - Test lifecycle (setup/teardown)
   LoginTests.java    - Authentication scenarios
   LogoutTests.java   - Session termination
   NavigationTests.java - Side menu navigation
   ProfileDropdownTests.java - User profile interactions
   AdvancedUITests.java - Complex UI interaction scenarios
```

## Key Design Decisions

- **Page Object Model** separates test logic from UI interaction, making tests readable and maintainable
- **Interface-driven pages** (`Page` interface + `BasePage` abstract class) enforce consistent structure across all page objects
- **Multi-environment config** supports switching between QA and production without code changes
- **Explicit waits** over implicit waits for reliable synchronization with dynamic UI elements
- **Centralized driver management** via factory pattern for clean browser lifecycle control

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- Chrome browser installed

### Run All Tests

```bash
mvn clean test
```

### Run in Headless Mode

```bash
mvn clean test -Dheadless=true
```

### Run a Specific Test Class

```bash
mvn clean test -Dtest=LoginTests
```

### Configuration

Default settings in `src/main/resources/config.properties`:

```properties
browser=chrome
headless=false
implicitWaitSec=5
explicitWaitSec=10
environment=qa
```

Override any property via `-D` flags:

```bash
mvn clean test -Dheadless=true -DexplicitWaitSec=15 -Denvironment=prod
```

## Test Suites

Configured via `testng.xml`:

| Suite | Tests |
|-------|-------|
| Login Tests | Valid login, invalid credentials, empty field validations |
| Navigation Tests | Side menu navigation, profile dropdown interactions |
| Advanced UI Tests | Complex UI scenarios and element interactions |

## Test Reports

After execution, TestNG generates reports in the `test-output/` directory:
- `test-output/index.html` - Detailed test report
- `test-output/emailable-report.html` - Summary report
