# AFAQY Automation Assessment

Automated test suite for the **Sign-up & Sign-out** flow on [AutomationExercise.com](https://automationexercise.com/).

---

## Tech Stack

| Layer | Tool |
|---|---|
| Language | Java 17 |
| Test Framework | TestNG 7.10 |
| Browser Automation | Selenium 4.21 |
| Reporting | Allure 2.27 |
| Random Data | Java Faker |
| Logging | Log4j2 |
| Build | Maven |
| Pattern | Page Object Model (POM) |

---

## Project Structure

```
afaqy-automation-assessment/
├── pom.xml
├── testng.xml
├── .gitignore
├── README.md
└── src/
    ├── main/java/com/afaqy/automation/
    │   ├── config/       ConfigReader.java
    │   ├── core/         BasePage · BaseTest · DriverFactory
    │   ├── data/         SignupUser · UserDataGenerator
    │   ├── enums/        BrowserType
    │   ├── pages/        HomePage · SignupLoginPage · AccountInfoPage · AccountCreatedPage
    │   └── utils/        ScreenshotUtils
    └── test/
        ├── java/com/afaqy/automation/
        │   ├── listeners/ TestListener · RetryAnalyzer
        │   └── tests/signup/ SignupTests
        └── resources/
            ├── config.properties
            └── log4j2.xml
```

---

## Test Scenarios

| ID | Scenario | Severity |
|---|---|---|
| TC01 | Full Signup + Signout — runs **3 times** with different random users | Critical |
| TC02 | Signup with **duplicate email** shows validation error | Normal |

### TC01 — Sign-up Flow Steps
1. Open `https://automationexercise.com`
2. Click **Signup / Login**
3. Enter randomly generated name + email → click **Signup**
4. Fill account info (title, password, DOB)
5. Fill address info (name, company, address, country, mobile)
6. Click **Create Account**
7. Verify **"ACCOUNT CREATED!"** confirmation
8. Click **Continue** → verify logged-in username in navbar
9. Click **Logout** → verify redirect to Signup/Login page

---

## Data-Driven Approach

`UserDataGenerator.generateMultiple(3)` is supplied as a TestNG `@DataProvider`.
Each row contains a unique `SignupUser` built by **Java Faker** —
names, emails, addresses, DOB and phone numbers are all randomised at runtime.
No hard-coded test data exists anywhere in the framework.

---

## How to Run

### Prerequisites
- Java 17+
- Maven 3.8+
- Chrome browser (ChromeDriver managed automatically by Selenium Manager)

### Run tests
```bash
mvn clean test
```

### Run on a different browser
```bash
mvn clean test -Dbrowser=firefox
```

### View Allure report
```bash
mvn allure:serve
```

---

## Configuration

`src/test/resources/config.properties`

```properties
base.url=https://automationexercise.com
browser=chrome        # chrome | firefox | edge
headless=false
maximize.window=true
page.load.timeout=30
```

---

## Reports & Artifacts

| Artifact | Location |
|---|---|
| Allure results | `target/allure-results/` |
| Log file | `logs/automation.log` |
| Failure screenshots | `screenshots/` |
