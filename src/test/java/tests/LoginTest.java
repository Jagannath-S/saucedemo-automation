package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
    }

    @Test
    public void validUserCanLogin() {
        // 1. Open https://www.saucedemo.com/
        driver.get("https://www.saucedemo.com/");

        // 2. Type standard_user in the username field
        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        // 3. Type secret_sauce in the password field
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        // 4. Click the Login button
        driver.findElement(By.id("login-button")).click();

        // 5. Check that the page heading is "Products"
        Assert.assertEquals(driver.findElement(By.className("title")).getText(), "Products");

    }

    @Test
    public void invalidPasswordShowsError() {
        // 1. Open https://www.saucedemo.com/
        driver.get("https://www.saucedemo.com/");

        // 2. Type standard_user in the username field
        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        // 3. Type the wrong password
        driver.findElement(By.id("password")).sendKeys("wrong_password");

        // 4. Click the Login button
        driver.findElement(By.id("login-button")).click();

        // 5. Check the error message
        String actualError = driver.findElement(By.cssSelector("[data-test='error']")).getText();
        Assert.assertEquals(actualError, "Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void lockedOutUserSeesError() {
        // 1. Open https://www.saucedemo.com/
        driver.get("https://www.saucedemo.com/");

        // 2. Type locked_out_user in the username field
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");

        // 3. Type the correct password
        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        // 4. Click the Login button
        driver.findElement(By.id("login-button")).click();

        // 5. Check the locked out user message
        String actualError = driver.findElement(By.cssSelector("[data-test='error']")).getText();
        Assert.assertEquals(actualError, "Epic sadface: Sorry, this user has been locked out.");

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}