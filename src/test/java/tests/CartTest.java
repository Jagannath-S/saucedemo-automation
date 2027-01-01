package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;

public class CartTest {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void addingProductUpdatesCartBadge() {
        // 1. Open the site and log in as standard_user
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        // 2. Add Sauce Labs Backpack to the cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        // 3. Check that the cart badge shows 1
        Assert.assertEquals(driver.findElement(By.cssSelector("[data-test='shopping-cart-badge']")).getText(), "1");

    }

    @Test
    public void addedProductAppearsInCart() {
        // 1. Open the site and log in as standard_user
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        // 2. Add Sauce Labs Backpack to the cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        // 3. Open the cart
        driver.findElement(By.cssSelector("[data-test='shopping-cart-link']")).click();

        // 4. Check that the product name is Sauce Labs Backpack
        String itemName = driver
                .findElement(By.cssSelector("[data-test='cart-list'] [data-test='inventory-item-name']")).getText();
        Assert.assertEquals(itemName, "Sauce Labs Backpack");

    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
