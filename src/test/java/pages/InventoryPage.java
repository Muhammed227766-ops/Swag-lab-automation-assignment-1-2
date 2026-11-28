package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class InventoryPage {

    WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By cartIcon = By.className("shopping_cart_link");
    private By products = By.className("inventory_item");

    private By linkedinIcon = By.cssSelector(".social_linkedin a");
    private By facebookIcon = By.cssSelector(".social_facebook a");
    private By twitterIcon = By.cssSelector(".social_twitter a");

    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutButton = By.id("logout_sidebar_link");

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

    // Find product by name
    private WebElement getProduct(String productName) {

        return driver.findElement(By.xpath(
                "//div[@class='inventory_item']" +
                        "[.//div[@class='inventory_item_name ' " +
                        "or @class='inventory_item_name']" +
                        "[normalize-space()='" + productName + "']]"
        ));
    }

    // Add product to cart
    public void addProduct(String productName) {

        getProduct(productName)
                .findElement(By.tagName("button"))
                .click();
    }

    // Get product price
    public double getProductPrice(String productName) {

        String price = getProduct(productName)
                .findElement(By.className("inventory_item_price"))
                .getText();

        return Double.parseDouble(price.replace("$", ""));
    }

    // Get product button text
    public String getProductButtonText(String productName) {

        return getProduct(productName)
                .findElement(By.tagName("button"))
                .getText();
    }

    // Open shopping cart
    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    // Click LinkedIn
    public void clickLinkedin() {
        driver.findElement(linkedinIcon).click();
    }

    // Click Facebook
    public void clickFacebook() {
        driver.findElement(facebookIcon).click();
    }

    // Click Twitter
    public void clickTwitter() {
        driver.findElement(twitterIcon).click();
    }

    // Logout
    public void logout() {

        driver.findElement(menuButton).click();
        driver.findElement(logoutButton).click();
    }
}