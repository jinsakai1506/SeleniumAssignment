
package com.cdac.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class UITest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {

        ChromeOptions options = new ChromeOptions();

        // Headless mode for Jenkins
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless");
        }

        options.addArguments("--window-size=1280,900");

        driver = new ChromeDriver(options);

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(10));

        System.out.println("Browser launched");
    }

    // Test Case 1: Textbox and Button

    @Test(priority = 1)
    public void loginTest() {

        driver.get(
            "https://the-internet.herokuapp.com/login"
        );

        // ID locator
        WebElement username =
            driver.findElement(By.id("username"));

        username.sendKeys("tomsmith");

        // CSS selector
        driver.findElement(
            By.cssSelector("#password")
        ).sendKeys("SuperSecretPassword!");

        // XPath locator
        driver.findElement(
            By.xpath("//button[@type='submit']")
        ).click();

        // Wait for successful login
        new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.urlContains("/secure"));

        String message = driver.findElement(
            By.id("flash")
        ).getText();

        Assert.assertTrue(
            message.contains("You logged into a secure area!"),
            "Login failed"
        );

        System.out.println("Login Test Passed");
    }

    // Test Case 2: Radio Button

    @Test(priority = 2)
    public void radioButtonTest() {

        driver.get("https://artoftesting.com/samplesiteforselenium");

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );

        WebElement male = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[type='radio'][id='male']")
            )
        );

        male.click();

        Assert.assertTrue(male.isSelected(),
            "Male radio button was not selected");

        System.out.println("Radio Button Test Passed");
    }
    // Test Case 3: Dropdown

    @Test(priority = 3)
    public void dropdownTest() {

        driver.get(
            "https://the-internet.herokuapp.com/dropdown"
        );

        WebElement element = driver.findElement(
            By.id("dropdown")
        );

        Select dropdown = new Select(element);

        dropdown.selectByVisibleText("Option 2");

        String selectedOption =
            dropdown.getFirstSelectedOption().getText();

        Assert.assertEquals(
            selectedOption,
            "Option 2",
            "Incorrect dropdown option selected"
        );

        System.out.println("Dropdown Test Passed");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }

        System.out.println("Browser closed");
    }
}
