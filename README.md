# AFAQY Automation Assessment

Automated test suite for the Sign-up flow on [AutomationExercise.com](https://automationexercise.com/).

---

## Tech Stack

| Layer | Tool |
|---|---|
| Language | Java 17 |
| Test Framework | TestNG 7.10 |
| Browser Automation | Selenium 4.21 |
| Test Reporting | Allure 2.27 |
| Data Generation | Java Faker |
| Data Serialisation | Jackson |
| Logging | Log4j2 |
| Build | Maven |
| Pattern | Page Object Model (POM) |

---

## Project Structure

```
afaqy-automation-assessment/
├── pom.xml
├── testng.xml
└── src/
    ├── main/java/com/afaqy/automation/
    │   ├── config/       ConfigReader.java
    │   ├── core/         BasePage.java · BaseTest.java · DriverFactory.java
    │   ├── data/         SignupUser.java · UserDataGenerator.java
    │   ├── enums/        BrowserType.java
    │   ├── pages/        HomePage · SignupLoginPage · AccountInfoPage · AccountCreatedPage
    │   └── utils/        ScreenshotUtils.java
    └── test/
        ├── java/com/afaqy/automation/
        │   ├── listeners/ TestListener.java · RetryAnalyzer.java
        │   └── tests/signup/ SignupTests.java
        └── resources/
            ├── config.properties
            └── log4j2.xml
```

---

## Test Scenarios

| ID | Scenario | Severity |
|---|---|---|
| TC01 | Full Sign-up + Sign-out with **randomly generated user** (runs 3 times with different data) | Critical |
| TC02 | Sign-up with **duplicate email** shows error message | Normal |

### Sign-up Flow (TC01)
1. Open `https://automationexercise.com`
2. Click **Signup / Login**
3. Enter randomly generated name + email → click **Signup**
4. Fill account information (title, password, DOB, newsletter)
5. Fill address information (name, company, address, country, mobile)
6. Click **Create Account**
7. Verify "ACCOUNT CREATED!" confirmation
8. Click **Continue** → verify logged-in state
9. Click **Logout** → verify redirect to Signup/Login page

---

## Data-Driven Approach

`UserDataGenerator.generateMultiple(3)` is supplied as a TestNG `@DataProvider`.  
Each row is a unique `SignupUser` built by **Java Faker** — names, emails, addresses, and phone numbers are all randomised at runtime. No hard-coded values exist in the test data.

---

## How to Run

### Prerequisites
- Java 17+
- Maven 3.8+
- Chrome browser (ChromeDriver is managed automatically by Selenium Manager)

### Run all tests
```bash
mvn clean test
```

### Run a specific browser
```bash
mvn clean test -Dbrowser=firefox
```

### Generate Allure report
```bash
mvn allure:serve
```
The report opens automatically in your default browser.

### Run headless
Set `headless=true` in `src/test/resources/config.properties`.

---

## Configuration

Edit `src/test/resources/config.properties`:

```properties
base.url=https://automationexercise.com
browser=chrome          # chrome | firefox | edge
headless=false
maximize.window=true
page.load.timeout=30
```

---

## Reports & Logs

| Artifact | Location |
|---|---|
| Allure results | `target/allure-results/` |
| Allure HTML report | `target/site/allure-maven-plugin/` |
| Log file | `logs/automation.log` |
| Failure screenshots | `screenshots/` |
