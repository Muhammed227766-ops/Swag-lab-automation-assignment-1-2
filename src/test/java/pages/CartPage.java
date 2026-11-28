package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Cart locators
    private By cartItems = By.className("cart_item");
    private By productNames = By.className("inventory_item_name");
    private By continueShopping = By.id("continue-shopping");
    private By checkoutButton = By.id("checkout");

    // Checkout locators
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By itemTotal = By.className("summary_subtotal_label");

    // Get cart items count
    public int getCartItemsCount() {

        return driver.findElements(cartItems).size();
    }

    // Get product names from cart
    public List<String> getCartProductNames() {

        List<String> names = new ArrayList<>();

        for (WebElement product :
                driver.findElements(productNames)) {

            names.add(product.getText());
        }

        return names;
    }

    // Remove product from cart
    public void removeProduct(String productName) {

        WebElement product = driver.findElement(By.xpath(
                "//div[@class='cart_item']" +
                        "[.//div[normalize-space()='" + productName + "']]"
        ));

        product.findElement(By.tagName("button")).click();
    }

    // Return to inventory page
    public void clickContinueShopping() {

        driver.findElement(continueShopping).click();
    }

    // Click checkout
    public void clickCheckout() {

        driver.findElement(checkoutButton).click();
    }

    // Enter checkout information
    public void enterCheckoutInformation(
            String firstName, String lastName, String postalCode) {

        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    // Click continue
    public void clickContinue() {

        driver.findElement(continueButton).click();
    }

    // Get item total price
    public double getItemTotal() {

        String total = driver.findElement(itemTotal).getText();

        total = total.replace("Item total: $", "");

        return Double.parseDouble(total);
    }

    // Get current URL
    public String getCurrentUrl() {

        return driver.getCurrentUrl();
    }

    // Check checkout information page
    public boolean isCheckoutInformationDisplayed() {

        return driver.findElement(firstNameField).isDisplayed();
    }
}