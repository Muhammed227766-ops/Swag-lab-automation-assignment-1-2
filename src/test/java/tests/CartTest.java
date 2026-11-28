package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import pages.CartPage;
import utils.DataDriven;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartTest extends BaseTest {

    // Login using valid credentials from JSON
    private void login() throws Exception {

        JSONObject data = DataDriven.jsonReader();

        JSONObject validLogin =
                (JSONObject) data.get("validLogin");

        String username = (String) validLogin.get("username");
        String password = (String) validLogin.get("password");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);
    }

    // Read product names from JSON
    private List<String> getProducts() throws Exception {

        JSONObject data = DataDriven.jsonReader();

        JSONArray cartProducts =
                (JSONArray) data.get("cartProducts");

        List<String> productNames = new ArrayList<>();

        for (Object product : cartProducts) {
            productNames.add((String) product);
        }

        return productNames;
    }

    // Add products to cart
    private void addProducts(List<String> products) {

        InventoryPage inventoryPage = new InventoryPage(driver);

        for (String product : products) {
            inventoryPage.addProduct(product);
        }
    }

    // Check social media URL
    private void verifySocialUrl(String expectedUrl) {

        String mainWindow = driver.getWindowHandle();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(d -> d.getWindowHandles().size() > 1);

        for (String window : driver.getWindowHandles()) {

            if (!window.equals(mainWindow)) {

                driver.switchTo().window(window);

                try {
                    wait.until(d ->
                            d.getCurrentUrl().contains(expectedUrl));

                    Assert.assertTrue(
                            driver.getCurrentUrl().contains(expectedUrl)
                    );

                } finally {

                    driver.close();
                    driver.switchTo().window(mainWindow);
                }

                break;
            }
        }
    }

    // Test Case 1: Verify social links
    @Test
    public void verifySocialLinks() throws Exception {

        login();

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.clickLinkedin();
        verifySocialUrl("linkedin");

        inventoryPage.clickFacebook();
        verifySocialUrl("facebook");

        inventoryPage.clickTwitter();
        verifySocialUrl("x.com");
    }

    // Test Case 2: Verify cart is empty
    @Test
    public void verifyCartIsEmpty() throws Exception {

        login();

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemsCount(), 0);
    }

    // Test Case 3: Add three products from JSON
    @Test
    public void verifyAddThreeProducts() throws Exception {

        login();

        List<String> products = getProducts();

        addProducts(products);

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemsCount(), 3);

        Assert.assertEquals(
                cartPage.getCartProductNames(), products
        );
    }

    // Test Case 4: Remove one product
    @Test
    public void verifyRemoveProduct() throws Exception {

        login();

        List<String> products = getProducts();

        addProducts(products);

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.openCart();

        CartPage cartPage = new CartPage(driver);

        String removedProduct = products.get(1);

        cartPage.removeProduct(removedProduct);

        Assert.assertEquals(cartPage.getCartItemsCount(), 2);

        cartPage.clickContinueShopping();

        Assert.assertEquals(
                inventoryPage.getProductButtonText(removedProduct),
                "Add to cart"
        );

        Assert.assertEquals(
                inventoryPage.getProductButtonText(products.get(0)),
                "Remove"
        );

        Assert.assertEquals(
                inventoryPage.getProductButtonText(products.get(2)),
                "Remove"
        );
    }

    // Test Case 5: Verify cart total price
    @Test
    public void verifyCartTotalPrice() throws Exception {

        login();

        List<String> products = getProducts();

        InventoryPage inventoryPage = new InventoryPage(driver);

        double expectedTotal = 0;

        // Read prices before adding products
        for (String product : products) {

            expectedTotal +=
                    inventoryPage.getProductPrice(product);
        }

        addProducts(products);

        inventoryPage.openCart();

        CartPage cartPage = new CartPage(driver);

        cartPage.clickCheckout();

        JSONObject data = DataDriven.jsonReader();

        JSONObject checkout =
                (JSONObject) data.get("checkoutInformation");

        String firstName = (String) checkout.get("firstName");
        String lastName = (String) checkout.get("lastName");
        String postalCode = (String) checkout.get("postalCode");

        cartPage.enterCheckoutInformation(
                firstName, lastName, postalCode
        );

        cartPage.clickContinue();

        double actualTotal = cartPage.getItemTotal();

        Assert.assertEquals(actualTotal, expectedTotal, 0.001);
    }

    // Test Case 6: Checkout with empty cart
    @Test
    public void verifyCheckoutWithEmptyCart() throws Exception {

        login();

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemsCount(), 0);

        cartPage.clickCheckout();

        // SauceDemo is reported to allow empty cart checkout
        Assert.assertTrue(
                cartPage.getCurrentUrl()
                        .contains("/checkout-step-one.html")
        );

        Assert.assertTrue(
                cartPage.isCheckoutInformationDisplayed()
        );
    }

    // Test Case 7: Cart state after logout and login
    @Test
    public void verifyCartAfterLogoutAndLogin() throws Exception {

        login();

        List<String> products = getProducts();

        List<String> selectedProducts = new ArrayList<>();

        selectedProducts.add(products.get(0));
        selectedProducts.add(products.get(1));

        addProducts(selectedProducts);

        InventoryPage inventoryPage = new InventoryPage(driver);

        inventoryPage.logout();

        // Login again with the same user
        login();

        inventoryPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartItemsCount(), 2);

        Assert.assertEquals(
                cartPage.getCartProductNames(), selectedProducts
        );
    }
}