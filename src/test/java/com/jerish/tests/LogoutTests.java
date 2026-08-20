package com.jerish.tests;

import com.jerish.core.Config;
import com.jerish.pages.DashboardPage;
import com.jerish.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTests extends BaseTest {

    @Test(description = "User can logout from Dashboard and see Login page")
    public void userCanLogout() {
        String user = Config.get("username");
        String pass = Config.get("password");

        // Login
        LoginPage login = new LoginPage(driver, wait);
        login.login(user, pass);

        // Verify Dashboard
        DashboardPage dashboard = new DashboardPage(driver, wait);
        Assert.assertTrue(dashboard.isLoaded(), "Dashboard should be loaded after login.");

        // Logout
        LoginPage backToLogin = dashboard.logout();
        Assert.assertTrue(backToLogin.isLoaded(), "Login page should be loaded after logout.");
    }
}