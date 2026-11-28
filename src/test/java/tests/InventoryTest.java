package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import utils.DataDriven;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    // Test Case 4: Verify inventory page elements
    @Test
    public void verifyInventoryPageElements() throws Exception {

        JSONObject data = DataDriven.jsonReader();

        JSONObject validLogin =
                (JSONObject) data.get("validLogin");

        JSONObject inventory =
                (JSONObject) data.get("inventory");

        String username = (String) validLogin.get("username");
        String password = (String) validLogin.get("password");

        String expectedTitle =
                (String) inventory.get("expectedTitle");

        int expectedProductCount =
                ((Long) inventory.get("expectedProductCount")).intValue();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        InventoryPage inventoryPage = new InventoryPage(driver);

        // Verify page title
        Assert.assertEquals(
                inventoryPage.getPageTitle(), expectedTitle
        );

        // Verify cart icon
        Assert.assertTrue(
                inventoryPage.isCartDisplayed()
        );

        // Verify products count
        Assert.assertEquals(
                inventoryPage.getProductsCount(), expectedProductCount
        );
    }
}