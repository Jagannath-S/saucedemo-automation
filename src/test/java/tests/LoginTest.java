package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginTest {

    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
    }

    @Test
    public void validUserCanLogin() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertEquals(productsPage.getHeading(), "Products");

    }

    @Test
    public void invalidPasswordShowsError() {
        loginPage.open();
        loginPage.login("standard_user", "wrong_password");
        String actualError = loginPage.getErrorMessage();
        Assert.assertEquals(actualError, "Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void lockedOutUserSeesError() {
        loginPage.open();
        loginPage.login("locked_out_user", "secret_sauce");
        String actualError = loginPage.getErrorMessage();
        Assert.assertEquals(actualError, "Epic sadface: Sorry, this user has been locked out.");

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}