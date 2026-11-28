package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryPage {

    WebDriver driver;

    // Constructor
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private final By cartIcon = By.className("shopping_cart_link");
    private final By products = By.className("inventory_item");

    // Get current URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Get page title
    public String getPageTitle() {
        return driver.getTitle();
    }

    // Check cart icon
    public boolean isCartDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    // Get displayed products count
    public int getProductsCount() {

        int count = 0;

        for (WebElement product : driver.findElements(products)) {
            if (product.isDisplayed()) {
                count++;
            }
        }

        return count;
    }
}