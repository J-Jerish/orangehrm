package com.jerish.tests;

import com.jerish.core.Config;
import com.jerish.pages.DashboardPage;
import com.jerish.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(description = "Valid login should navigate to Dashboard")
    public void validLogin_shouldShowDashboard() {
        String user = Config.get("username");
        String pass = Config.get("password");

        LoginPage login = new LoginPage(driver, wait);
        login.login(user, pass);

        DashboardPage dashboard = new DashboardPage(driver, wait);
        Assert.assertTrue(dashboard.isLoaded(), "Dashboard was not loaded after valid login.");
    }

    @Test(description = "Invalid login should show 'Invalid credentials' message")
    public void invalidLogin_shouldShowError() {
        LoginPage login = new LoginPage(driver, wait);
        login.login("Admin", "wrongPassword!");

        String msg = login.getInvalidCredentialsMessage();
        Assert.assertEquals(msg, "Invalid credentials", "Expected 'Invalid credentials' error.");
    }

    @Test(description = "Empty credentials should show 'Required' validation messages")
    public void emptyCredentials_shouldShowRequiredValidation() {
        LoginPage login = new LoginPage(driver, wait);
        login.clickLogin();

        int validations = login.countRequiredValidationMessages();
        Assert.assertTrue(validations >= 1, "Expected at least one 'Required' validation.");
    }
}