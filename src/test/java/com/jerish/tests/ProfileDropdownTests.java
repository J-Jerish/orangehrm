// ABOUTME: Tests for user profile dropdown functionality.
// ABOUTME: Validates dropdown options, About modal, and Change Password navigation.

package com.jerish.tests;

import com.jerish.core.Config;
import com.jerish.pages.DashboardPage;
import com.jerish.pages.LoginPage;
import com.jerish.pages.ProfileDropdownPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class ProfileDropdownTests extends BaseTest {

    private ProfileDropdownPage profileDropdown;

    @BeforeMethod(dependsOnMethods = "setUp")
    public void loginFirst() {
        LoginPage login = new LoginPage(driver, wait);
        login.login(Config.get("username"), Config.get("password"));

        DashboardPage dashboard = new DashboardPage(driver, wait);
        Assert.assertTrue(dashboard.isLoaded(), "Dashboard must load before profile tests.");

        profileDropdown = new ProfileDropdownPage(driver, wait);
    }

    @Test(description = "Profile dropdown displays logged-in user name")
    public void profileDropdown_shouldShowUserName() {
        String name = profileDropdown.getDisplayedUserName();
        Assert.assertFalse(name.isEmpty(), "User name should be displayed in the top bar.");
    }

    @Test(description = "Profile dropdown contains expected options")
    public void profileDropdown_shouldContainExpectedOptions() {
        List<String> options = profileDropdown.getDropdownOptions();

        Assert.assertTrue(options.contains("About"), "Dropdown should contain 'About'.");
        Assert.assertTrue(options.contains("Logout"), "Dropdown should contain 'Logout'.");
        Assert.assertTrue(options.contains("Change Password"), "Dropdown should contain 'Change Password'.");
    }

    @Test(description = "About modal opens and closes correctly")
    public void aboutModal_shouldOpenAndClose() {
        profileDropdown.clickAbout();

        Assert.assertTrue(profileDropdown.isAboutModalDisplayed(),
                "About modal should be displayed after clicking 'About'.");

        profileDropdown.closeAboutModal();
    }

    @Test(description = "Change Password navigates to update password page")
    public void changePassword_shouldNavigateToPasswordPage() {
        profileDropdown.clickChangePassword();

        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.urlContains("updatePassword"));
        Assert.assertTrue(driver.getCurrentUrl().contains("updatePassword"),
                "Should navigate to Change Password page.");
    }
}
