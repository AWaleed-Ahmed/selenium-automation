# Selenium Automation – Assignment No. 7

Java + Selenium WebDriver 4 + TestNG framework using the **Page Object Model**.
Application under test: [SauceDemo](https://www.saucedemo.com) (public demo shop).
Credentials used: `standard_user` / `secret_sauce`, plus `locked_out_user` for the failure case.

## Prerequisites
- JDK 17+
- Maven 3.8+
- Google Chrome (Firefox also supported via `-Dbrowser=firefox`)
- Internet access (the site is public; Selenium Manager downloads the matching driver automatically, no manual chromedriver setup)

## How to run
```bash
mvn test                       # headless Chrome (default)
mvn test -Dheadless=false      # visible browser
mvn test -Dbrowser=firefox     # other browser
mvn test -Dtest=LoginFailureTest   # a single class (ignores testng.xml)
```
Defaults live in `src/test/resources/config.properties`; any `-D` flag overrides them.
Reports: `target/surefire-reports/`. Screenshots of failed tests: `screenshots/`.

## Structure
```
testng.xml                          suite: login failure, login success, product navigation
src/main/java/com/automation/
  pages/   BasePage                 reusable commands: click, type, getText, selectByVisibleText, explicit waits
           LoginPage                locators + actions for the login screen
           InventoryPage            product list, cart icon, burger menu, sort dropdown
           ProductDetailPage        name, price, description, add to cart, back to products
  utils/   ConfigReader, DriverManager (ThreadLocal driver), ScreenshotUtil
src/test/java/com/automation/
  base/BaseTest                     driver setup/teardown per test
  listeners/TestListener            screenshot on failure
  tests/   LoginFailureTest         invalid user/password, empty fields, locked-out user (exact messages)
           LoginSuccessTest         redirect URL, title/header, product list, cart, burger menu, sorting, logout
           ProductNavigationTest    product detail validation, add to cart, back to products
```
Tests contain only flow and assertions; locators and Selenium calls live in the page classes.

## Test cases (15 executions)
| Class | Coverage |
|---|---|
| LoginFailureTest | 6 data-driven invalid/empty credential cases + locked-out user |
| LoginSuccessTest | valid login/redirect, homepage products & cart, burger menu, logout, sort dropdown |
| ProductNavigationTest | product details, add to cart, back to products |
