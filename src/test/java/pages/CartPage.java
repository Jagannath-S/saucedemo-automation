package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    // Locators
    private By itemName = By.cssSelector("[data-test='cart-list'] [data-test='inventory-item-name']");

    // Receives the browser from the test
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public String getItemName() {
        return driver.findElement(itemName).getText();
    }

}
