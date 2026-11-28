package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import utils.DataDriven;

import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // Test Case 1: Verify successful login
    @Test
    public void verifySuccessfulLogin() throws Exception {

        JSONObject data = DataDriven.jsonReader();

        JSONObject validLogin =
                (JSONObject) data.get("validLogin");

        String username = (String) validLogin.get("username");
        String password = (String) validLogin.get("password");
        String expectedUrl = (String) validLogin.get("expectedUrl");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertTrue(
                inventoryPage.getCurrentUrl().contains(expectedUrl)
        );
    }

    // Test Case 2: Verify invalid login
    @Test
    public void verifyInvalidLogin() throws Exception {

        JSONObject data = DataDriven.jsonReader();

        JSONObject invalidLogin =
                (JSONObject) data.get("invalidLogin");

        String username = (String) invalidLogin.get("username");
        String password = (String) invalidLogin.get("password");
        String expectedError =
                (String) invalidLogin.get("expectedError");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(expectedError)
        );
    }

    // Test Case 3: Verify login without password
    @Test
    public void verifyLoginWithoutPassword() throws Exception {

        JSONObject data = DataDriven.jsonReader();

        JSONObject loginWithoutPassword =
                (JSONObject) data.get("loginWithoutPassword");

        String username =
                (String) loginWithoutPassword.get("username");

        String password =
                (String) loginWithoutPassword.get("password");

        String expectedError =
                (String) loginWithoutPassword.get("expectedError");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        Assert.assertTrue(
                loginPage.getErrorMessage().contains(expectedError)
        );
    }
}