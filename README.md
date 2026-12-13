# Sauce Demo – Manual and Automated UI Testing

Final project: manual and automated UI testing of the web application [Sauce Demo](https://www.saucedemo.com/).

**Author:** Andjela Pavlovic

## Project overview

- **Manual testing:** 62 test cases and 15 bug reports with screenshots
- **Automated testing:** 57 UI tests written in Java using the Page Object Model (POM) with Page Factory
- Test data (usernames and passwords) is read from an Excel file

## Technologies

- Java
- Selenium WebDriver
- TestNG
- Maven
- Apache POI (reading test data from Excel)
- Mozilla Firefox
- IntelliJ IDEA

## Project structure

```
SauceDemoProject
├── pom.xml
├── testng.xml
├── README.md
└── src/test
    ├── java
    │   ├── Base
    │   │   ├── BaseTest.java              # opens and closes the browser for every test
    │   │   └── ExcelReader.java           # reads test data from Excel
    │   ├── Pages                          # Page Object Model - one class per page
    │   │   ├── LoginPage.java
    │   │   ├── ProductsPage.java
    │   │   ├── ProductDetailsPage.java
    │   │   ├── CartPage.java
    │   │   ├── CheckoutInformationPage.java
    │   │   ├── CheckoutOverviewPage.java
    │   │   ├── CheckoutCompletePage.java
    │   │   ├── MenuPage.java
    │   │   └── FooterPage.java
    │   └── Tests
    │       ├── LoginTest.java
    │       ├── ProductsTest.java
    │       ├── ProductDetailsTest.java
    │       ├── CartTest.java
    │       ├── CheckoutTest.java
    │       ├── MenuTest.java
    │       └── FooterTest.java
    └── resources
        └── Sauce Demo - Test Documentation.xlsx   # test cases, bug reports and test data
```

## Test documentation

The Excel file in `src/test/resources` contains:

| Sheet | Content |
|---|---|
| Summary | project information and test statistics |
| Test Cases | 62 test cases with manual and automation status |
| Bug Reports | 15 bug reports |
| Users | usernames and passwords used by the automated tests |

Screenshots of all bugs are in the `Screenshots` folder.

## How to run the tests

1. Clone the repository and open it in IntelliJ IDEA
2. Wait for Maven to download the dependencies
3. Make sure Mozilla Firefox is installed
4. Right-click `testng.xml` → **Run**

## Test results

| Test class | Tests | Passed | Failed |
|---|---|---|---|
| LoginTest | 16 | 16 | 0 |
| ProductsTest | 13 | 8 | 5 |
| ProductDetailsTest | 4 | 3 | 1 |
| CartTest | 4 | 3 | 1 |
| CheckoutTest | 11 | 8 | 3 |
| MenuTest | 6 | 5 | 1 |
| FooterTest | 3 | 3 | 0 |
| **Total** | **57** | **46** | **11** |

All 11 failed tests are **expected failures**. They check the correct behaviour of the application and fail because of the bugs listed in the Bug Reports. When a bug is fixed, the related test will pass.

## Found bugs (summary)

| Bug | User | Description |
|---|---|---|
| Bug-01 | problem_user | All products show the same image |
| Bug-02 | visual_user | Wrong image for Sauce Labs Backpack |
| Bug-03 | performance_glitch_user | Login takes longer than 3 seconds |
| Bug-04 | problem_user | Sorting does not change the order of products |
| Bug-05 | problem_user | Not all products can be added to the cart |
| Bug-06 | problem_user | "Remove" button does not remove the product |
| Bug-07 | visual_user | Prices and layout differ from standard_user |
| Bug-08 | standard_user | Opening a product in a new tab shows the Products page |
| Bug-09 | problem_user | Clicking a product opens a different product |
| Bug-10 | standard_user | Checkout can be completed with an empty cart |
| Bug-11 | standard_user | Postal Code accepts letters and special characters |
| Bug-12 | problem_user | Text typed into Last Name goes to First Name |
| Bug-13 | error_user | Last Name field does not accept input |
| Bug-14 | standard_user | "Reset App State" does not reset the "Remove" buttons |
| Bug-15 | standard_user | Improvement: product quantity cannot be changed in the cart |

## Not automated test cases

| Test case | Reason |
|---|---|
| TC-13 | Login time depends on network speed, so the test would be unstable |
| TC-32 | The browser context menu ("Open link in new tab") cannot be controlled by Selenium |
| TC-54 – TC-56 | Dynamic Catalog – tested manually |


## Note

Tests are run in Mozilla Firefox. Test data is stored in the "Users" sheet of the Excel file.