# Selenium Automation Framework - Training Documentation

**Project:** OrangeHRM Demo Automation  
**URL:** https://opensource-demo.orangehrmlive.com  
**Tech Stack:** Java 17 + Selenium 4.46.0 + TestNG + Maven  

---

## Project Structure

```
orangehrm/
├── pom.xml                          # Maven build config
├── testng.xml                       # Test suite configuration
├── src/main/java/com/jerish/
│   ├── core/
│   │   ├── Config.java              # Environment-aware config reader
│   │   ├── DriverFactory.java       # Browser instantiation factory
│   │   ├── JsUtil.java              # JavaScriptExecutor utility
│   │   └── ScreenshotUtil.java      # Failure screenshot capture
│   └── pages/
│       ├── Page.java                # Interface - page contract
│       ├── BasePage.java            # Abstract class - shared page behavior
│       ├── LoginPage.java           # Login page interactions
│       ├── DashboardPage.java       # Dashboard page interactions
│       ├── SideMenuPage.java        # Left sidebar navigation
│       └── ProfileDropdownPage.java # User profile dropdown
├── src/main/resources/
│   ├── config.properties            # Base config (browser, waits)
│   ├── qa.properties                # QA environment settings
│   └── prod.properties              # Production environment settings
└── src/test/java/com/jerish/tests/
    ├── BaseTest.java                # Test lifecycle management
    ├── LoginTests.java              # Login validation tests
    ├── LogoutTests.java             # Logout flow test
    ├── NavigationTests.java         # Menu navigation tests
    ├── ProfileDropdownTests.java    # Profile dropdown tests
    └── AdvancedUITests.java         # Advanced Selenium tests
```

---

## Week 1: Environment Setup & Java Basics

### Objective
Set up the development environment and build a working Maven project that exercises core Java fundamentals.

### What Was Done
- Installed JDK 17 (Microsoft OpenJDK) and configured `JAVA_HOME`
- Created Maven project with proper dependency management
- Configured `pom.xml` with Selenium 4.46.0, TestNG 7.9.0, and Commons IO
- Project compiles and builds successfully with `mvn clean install`

### Java Basics — As Applied in the Framework

Rather than isolated exercises, Java fundamentals are demonstrated through real framework code:

| Concept | Where It's Used |
|---------|-----------------|
| **Loops (`for`, enhanced `for`)** | `SideMenuPage.getVisibleMenuCount()` — iterates elements, filters displayed ones |
| **`while` loop** | `DashboardPage.openUserDropdown()` — retry loop with attempt counter |
| **Methods with parameters & return types** | Every page object method (e.g., `login(String user, String pass)`) |
| **Method overloading** | `Config.get(String)`, `Config.getInt(String)`, `Config.getBoolean(String)` |
| **Arrays** | `DataProvider` in `NavigationTests` returns `Object[][]` for parameterized tests |
| **String operations** | `LoginPage.getInvalidCredentialsMessage()` — `getText().trim()` |
| **Conditionals** | `DriverFactory.create()` — `switch` on browser, `if` on headless mode |

### Deliverables
- Maven project builds successfully (`mvn clean install` — BUILD SUCCESS)
- All dependencies resolve and compile
- Project structure follows Maven standard layout

---

## Week 2: OOP Concepts & Collections

### Objective
Apply object-oriented design principles and use Java Collections within the automation framework.

### What Was Done
- Created `Page` interface defining the contract all page objects must follow
- Created `BasePage` abstract class with shared wait utilities
- All page objects use inheritance, encapsulation, and polymorphism
- Collections (List, Map, Stream) used throughout page objects and tests

### OOP Hierarchy in the Framework

```
Page (interface)
  └── BasePage (abstract class)
        ├── LoginPage
        ├── DashboardPage
        ├── SideMenuPage
        └── ProfileDropdownPage

BaseTest (concrete class)
  ├── LoginTests
  ├── LogoutTests
  ├── NavigationTests
  ├── ProfileDropdownTests
  └── AdvancedUITests
```

### OOP Concepts — Implementation

| Concept | Implementation | File |
|---------|---------------|------|
| **Interface** | `Page.java` — defines `isLoaded()` contract that all pages must fulfill | `Page.java` |
| **Abstract Class** | `BasePage.java` — shared `waitForVisible()`, `waitForClickable()`, `waitForAllVisible()`, `waitForUrl()` | `BasePage.java` |
| **Inheritance** | All page objects extend `BasePage`; all test classes extend `BaseTest` | All pages & tests |
| **Encapsulation** | Locators are `private final By`; only public methods expose behavior | All page objects |
| **Polymorphism** | Each page implements `isLoaded()` differently — `LoginPage` checks URL pattern, `DashboardPage` checks header element, `SideMenuPage` checks menu items | All page objects |

### Collections — As Used in the Framework

| Collection | Where It's Used | Operation |
|------------|-----------------|-----------|
| `List<String>` | `SideMenuPage.getAllMenuItemNames()` | Stream, map, filter, collect |
| `List<String>` | `ProfileDropdownPage.getDropdownOptions()` | Stream, map, collect |
| `List<WebElement>` | `LoginPage.countRequiredValidationMessages()` | Size check on visibility wait |
| `Set<String>` | `AdvancedUITests.windowHandling` | `driver.getWindowHandles()` returns Set, iterated to find new handle |
| `Map (Properties)` | `Config.java` | Key-value lookup with `getOrDefault`, environment layering |
| `Stream API` | `SideMenuPage.getVisibleMenuCount()` | `.stream().filter().count()` |
| `Collectors.toList()` | Multiple page objects | Terminal stream operation |

---

## Week 3: Selenium Basics

### Objective
Launch browser, navigate to OrangeHRM, locate elements, and perform basic interactions.

### What Was Done
- Browser launch via `DriverFactory` with Selenium Manager (auto-downloads driver)
- Element location using CSS selectors and XPath
- Basic interactions: `click()`, `sendKeys()`, `clear()`
- Implicit and explicit waits configured

### Locator Strategies Used

| Strategy | Example | Where Used |
|----------|---------|------------|
| `By.name()` | `By.name("username")` | LoginPage — username/password fields |
| `By.cssSelector()` | `By.cssSelector("button[type='submit']")` | LoginPage — login button |
| `By.xpath()` | `By.xpath("//h6[normalize-space()='Dashboard']")` | DashboardPage — header verification |
| `By.cssSelector()` (class) | `By.cssSelector(".oxd-main-menu-item")` | SideMenuPage — menu items |

### Wait Strategies

| Type | Configuration | Purpose |
|------|---------------|---------|
| Implicit Wait | 5 seconds (from config) | Default wait for element presence |
| Explicit Wait | 10 seconds (from config) | Targeted waits with conditions |
| `ExpectedConditions.visibilityOfElementLocated` | Used throughout | Wait until element is visible |
| `ExpectedConditions.elementToBeClickable` | Used throughout | Wait until element is interactable |
| `ExpectedConditions.urlContains` | Navigation verification | Wait for page navigation |

### Test Cases

| # | Test Case | File | What It Validates |
|---|-----------|------|-------------------|
| 1 | Launch OrangeHRM login page | `LoginTests.java` | Browser opens, navigates to base URL |
| 2 | Enter username & password | `LoginTests.java` | `sendKeys()` works on input fields |
| 3 | Click Login button | `LoginTests.java` | `click()` triggers form submission |
| 4 | Verify dashboard page loads | `LoginTests.java` | URL and header element confirm navigation |

---

## Week 4: TestNG & Assertions

### Objective
Structure tests using TestNG annotations, assertions, and XML-based execution.

### What Was Done
- TestNG annotations for test lifecycle management
- Multiple assertion types for validation
- `testng.xml` for organized suite execution
- Test grouping by functionality

### TestNG Features Used

| Feature | Usage |
|---------|-------|
| `@Test` | Marks test methods with descriptions |
| `@BeforeMethod` | Sets up browser before each test |
| `@AfterMethod` | Tears down browser, captures screenshot on failure |
| `@DataProvider` | Supplies multiple data sets to navigation tests |
| `dependsOnMethods` | Ensures login completes before dependent tests |
| `description` | Documents test intent |
| `alwaysRun` | Ensures teardown runs even if test fails |

### Assertions Used

| Assertion | Purpose | Example |
|-----------|---------|---------|
| `Assert.assertTrue` | Verify condition is true | Dashboard loaded check |
| `Assert.assertFalse` | Verify condition is false | Confirm dialog returns false |
| `Assert.assertEquals` | Exact match comparison | Error message text validation |
| `Assert.assertNotNull` | Verify object exists | Attribute value check |
| `Assert.assertNotEquals` | Verify values differ | Window handle comparison |

### Test Cases

| # | Test Case | File | Assertion Used |
|---|-----------|------|----------------|
| 1 | Valid login navigates to Dashboard | `LoginTests.java` | `assertTrue(dashboard.isLoaded())` |
| 2 | Invalid login shows error message | `LoginTests.java` | `assertEquals(msg, "Invalid credentials")` |
| 3 | Empty credentials show Required validation | `LoginTests.java` | `assertTrue(validations >= 1)` |

### testng.xml Structure

```xml
<suite name="OrangeHRM Suite">
    <test name="Login Tests">        <!-- LoginTests, LogoutTests -->
    <test name="Navigation Tests">   <!-- NavigationTests, ProfileDropdownTests -->
    <test name="Advanced UI Tests">  <!-- AdvancedUITests -->
</suite>
```

---

## Week 5: Framework Creation

### Objective
Build a reusable base framework with browser management and configuration.

### What Was Done
- `BaseTest` class managing WebDriver lifecycle
- `DriverFactory` for config-driven browser instantiation
- Headless mode support
- Automatic screenshot on test failure

### Architecture

```
BaseTest (setUp / tearDown)
    │
    ├── creates WebDriver via DriverFactory.create()
    ├── configures waits from config.properties
    ├── navigates to baseUrl
    └── on failure: captures screenshot via ScreenshotUtil
```

### DriverFactory Features

| Feature | Implementation |
|---------|---------------|
| Browser selection | `switch(browser)` from config — currently Chrome, extensible |
| Headless mode | `--headless=new` flag when `headless=true` |
| Window maximization | `--start-maximized` ChromeOption |
| Implicit wait | Configured from `implicitWaitSec` property |
| Driver management | Selenium Manager auto-handles chromedriver |

### BaseTest Lifecycle

```
@BeforeMethod:
  1. Create WebDriver (DriverFactory)
  2. Set implicit wait
  3. Create WebDriverWait
  4. Navigate to baseUrl

@AfterMethod:
  1. Check test result
  2. If FAILURE → capture screenshot
  3. Quit browser
```

---

## Week 6: Page Object Model (POM)

### Objective
Separate page interactions from test logic for maintainability.

### What Was Done
- Created page classes for each application page
- All locators live inside page classes (zero locators in tests)
- Page methods return page objects enabling fluent navigation
- Tests read as business flows, not Selenium commands

### Design Principles Applied

| Principle | How It's Applied |
|-----------|-----------------|
| Single Responsibility | Each page class owns one page's interactions |
| Encapsulation | Locators are `private final`, only methods are public |
| Fluent Navigation | `dashboard.logout()` returns `LoginPage` |
| No Locators in Tests | Tests call `loginPage.login(user, pass)` not `driver.findElement(...)` |

### Page Objects

| Page Class | Responsibility | Key Methods |
|------------|---------------|-------------|
| `LoginPage` | Login form interactions | `login()`, `clickLogin()`, `getInvalidCredentialsMessage()`, `countRequiredValidationMessages()` |
| `DashboardPage` | Dashboard verification and logout | `isLoaded()`, `logout()` |
| `SideMenuPage` | Left nav interactions | `navigateTo()`, `hoverMenuItem()`, `searchMenu()`, `getAllMenuItemNames()` |
| `ProfileDropdownPage` | User dropdown actions | `openDropdown()`, `getDropdownOptions()`, `clickAbout()`, `clickChangePassword()` |

### Test Cases

| # | Test Case | File | POM Usage |
|---|-----------|------|-----------|
| 1 | Login using POM | `LoginTests.java` | `LoginPage.login()` → `DashboardPage.isLoaded()` |
| 2 | Logout functionality | `LogoutTests.java` | `DashboardPage.logout()` → returns `LoginPage` |

---

## Week 7: Utilities & Config Management

### Objective
Make the framework scalable with externalized configuration and reusable utilities.

### What Was Done
- `Config` class with environment-aware property loading
- Multi-environment support (QA, Production)
- System property override capability (`-Denv=prod`)
- `ScreenshotUtil` for failure evidence
- `JsUtil` for JavaScript operations

### Config System

```
Loading Order:
  1. config.properties (base: browser, waits, default env)
  2. {env}.properties (environment-specific: URL, credentials)
  3. System properties override both (-Dkey=value)
```

| File | Contents |
|------|----------|
| `config.properties` | `browser=chrome`, `headless=false`, `implicitWaitSec=5`, `explicitWaitSec=10`, `environment=qa` |
| `qa.properties` | `baseUrl=https://opensource-demo.orangehrmlive.com`, `username=Admin`, `password=admin123` |
| `prod.properties` | `baseUrl=https://prod.orangehrm.com`, `username=prodUser`, `password=prodPassword` |

### Running in Different Environments

```bash
# Default (QA)
mvn test

# Production
mvn test -Denv=prod

# Override specific property
mvn test -DbaseUrl=https://staging.orangehrm.com
```

### ScreenshotUtil

- Triggers automatically on test failure (via `@AfterMethod`)
- Saves to `screenshots/` directory
- Filename format: `{testName}_{yyyyMMdd_HHmmss}.png`

---

## Week 8: Advanced Selenium

### Objective
Handle complex UI scenarios: alerts, windows, Actions class, JavaScriptExecutor.

### What Was Done
- Alert handling (accept, dismiss, sendKeys)
- Multiple window/tab management
- Actions class (hover, right-click, move by offset)
- JavaScriptExecutor (scroll, click, highlight, read attributes)
- Menu navigation with DataProvider
- Profile dropdown validation

### Advanced Techniques Covered

#### 1. JavaScriptExecutor (`JsUtil.java`)

| Method | What It Does |
|--------|--------------|
| `scrollToElement(element)` | Smooth scroll to center an element |
| `scrollToBottom()` / `scrollToTop()` | Page-level scroll |
| `click(element)` | JS click (bypasses overlay issues) |
| `getPageTitle()` | Read document.title via JS |
| `getAttribute(element, attr)` | Read attributes via JS |
| `highlightElement(element)` | Add red border (debugging aid) |
| `executeScript(script, args)` | Run arbitrary JavaScript |

#### 2. Actions Class

| Action | Test | Method Used |
|--------|------|-------------|
| Hover over menu item | `NavigationTests.hoverShouldHighlightItem` | `Actions.moveToElement()` |
| Right-click | `AdvancedUITests.actions_rightClickShouldWork` | `Actions.contextClick()` |
| Move by offset | `AdvancedUITests.actions_moveByOffsetShouldWork` | `Actions.moveToElement(el, x, y)` |

#### 3. Alert Handling

| Alert Type | Test | Handling |
|------------|------|----------|
| `alert()` | `alertHandling_shouldAcceptAlert` | `alert.accept()` |
| `confirm()` | `alertHandling_shouldDismissConfirm` | `alert.dismiss()` → returns false |
| `prompt()` | `alertHandling_shouldSendKeysToPrompt` | `alert.sendKeys("text")` → `alert.accept()` |

#### 4. Window Handling

| Operation | Test | Code |
|-----------|------|------|
| Open new tab | `windowHandling_shouldSwitchBetweenWindows` | `window.open(url, '_blank')` via JS |
| Get all handles | Same | `driver.getWindowHandles()` |
| Switch to window | Same | `driver.switchTo().window(handle)` |
| Close and return | Same | `driver.close()` → `switchTo().window(original)` |

### Test Cases

| # | Test Case | File | Technique |
|---|-----------|------|-----------|
| 1 | Navigate to Admin module | `NavigationTests.java` | Side menu click + URL verification |
| 2 | Navigate to PIM module | `NavigationTests.java` | DataProvider-driven navigation |
| 3 | Navigate to Leave module | `NavigationTests.java` | DataProvider-driven navigation |
| 4 | Navigate to Recruitment module | `NavigationTests.java` | DataProvider-driven navigation |
| 5 | Verify all menu items present | `NavigationTests.java` | List collection + assertions |
| 6 | Hover highlights menu item | `NavigationTests.java` | Actions.moveToElement() |
| 7 | Menu search filters items | `NavigationTests.java` | sendKeys + count verification |
| 8 | Profile shows user name | `ProfileDropdownTests.java` | Text extraction |
| 9 | Dropdown contains expected options | `ProfileDropdownTests.java` | List.contains() assertions |
| 10 | About modal opens and closes | `ProfileDropdownTests.java` | Modal visibility checks |
| 11 | Change Password navigation | `ProfileDropdownTests.java` | URL verification |
| 12 | JS: Get page title | `AdvancedUITests.java` | JavaScriptExecutor |
| 13 | JS: Scroll page | `AdvancedUITests.java` | scrollTo + pageYOffset |
| 14 | JS: Click element | `AdvancedUITests.java` | arguments[0].click() |
| 15 | JS: Highlight & read attributes | `AdvancedUITests.java` | style.border + getAttribute |
| 16 | Actions: Right-click | `AdvancedUITests.java` | contextClick() |
| 17 | Actions: Move by offset | `AdvancedUITests.java` | moveToElement(el, x, y) |
| 18 | Handle multiple windows | `AdvancedUITests.java` | window.open + switchTo |
| 19 | Accept JS alert | `AdvancedUITests.java` | alert.accept() |
| 20 | Dismiss JS confirm | `AdvancedUITests.java` | alert.dismiss() |
| 21 | Send keys to JS prompt | `AdvancedUITests.java` | alert.sendKeys() + accept() |

---

## Test Execution Summary

### Full Suite Results

```
Tests run: 25, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

### Test Distribution

| Test Class | Test Count | Category |
|------------|-----------|----------|
| `LoginTests` | 3 | Login validation |
| `LogoutTests` | 1 | Session management |
| `NavigationTests` | 7 (4 via DataProvider + 3) | Menu navigation |
| `ProfileDropdownTests` | 4 | User profile |
| `AdvancedUITests` | 10 | Advanced techniques |
| **Total** | **25** | |

### How to Run

```bash
# Run full suite
mvn clean test

# Run specific test class
mvn test -Dtest=LoginTests

# Run in headless mode
mvn test -Dheadless=true

# Run against production
mvn test -Denv=prod

# Run specific testng.xml group
mvn test -DsuiteXmlFile=testng.xml
```

---

## Skills Demonstrated (Summary)

| Category | Skills |
|----------|--------|
| **Java Core** | Loops (for, while, enhanced for), methods (parameters, return types, overloading), arrays (Object[][]), OOP (interface, abstraction, inheritance, encapsulation, polymorphism), Collections (List, Set, Map, Properties), Streams (filter, map, collect) |
| **Selenium** | WebDriver, locators (CSS/XPath/name), waits (implicit/explicit), Actions (hover, right-click, offset), JavaScriptExecutor (scroll, click, highlight, attributes), alerts (accept/dismiss/sendKeys), multiple windows |
| **TestNG** | Annotations (@Test, @BeforeMethod, @AfterMethod, @DataProvider), assertions (assertTrue, assertEquals, assertFalse, assertNotNull, assertNotEquals), testng.xml suite organization, dependsOnMethods, alwaysRun |
| **Framework Design** | Page Object Model, Interface + Abstract Base class hierarchy, Factory pattern (DriverFactory), Config management with environment switching, Reusable utilities (JsUtil, ScreenshotUtil) |
| **Build Tools** | Maven (dependency management, surefire plugin, system property overrides, standard directory layout) |
| **Best Practices** | Zero locators in tests, config-driven execution, automatic failure screenshots, environment separation (qa/prod), fluent page navigation (methods return page objects) |
