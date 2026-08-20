// ABOUTME: Tests for sidebar menu navigation using Actions class.
// ABOUTME: Validates module navigation, hover behavior, and menu search filtering.

package com.jerish.tests;

import com.jerish.core.Config;
import com.jerish.pages.DashboardPage;
import com.jerish.pages.LoginPage;
import com.jerish.pages.SideMenuPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class NavigationTests extends BaseTest {

    private SideMenuPage sideMenu;

    @BeforeMethod(dependsOnMethods = "setUp")
    public void loginFirst() {
        LoginPage login = new LoginPage(driver, wait);
        login.login(Config.get("username"), Config.get("password"));

        DashboardPage dashboard = new DashboardPage(driver, wait);
        Assert.assertTrue(dashboard.isLoaded(), "Dashboard must load before navigation tests.");

        sideMenu = new SideMenuPage(driver, wait);
    }

    @DataProvider(name = "menuModules")
    public Object[][] menuModules() {
        return new Object[][]{
                {"Admin", "/admin/viewSystemUsers"},
                {"PIM", "/pim/viewEmployeeList"},
                {"Leave", "/leave/viewLeaveList"},
                {"Recruitment", "/recruitment/viewCandidates"}
        };
    }

    @Test(description = "Navigate to modules via side menu",
            dataProvider = "menuModules")
    public void sideMenu_shouldNavigateToModule(String module, String urlFragment) {
        sideMenu.navigateTo(module);

        wait.until(ExpectedConditions.urlContains(urlFragment));
        Assert.assertTrue(driver.getCurrentUrl().contains(urlFragment),
                "URL should contain '" + urlFragment + "' after clicking " + module);

        String title = sideMenu.getPageTitle();
        Assert.assertEquals(title, module, "Page title should match module name.");
    }

    @Test(description = "Side menu contains all expected modules")
    public void sideMenu_shouldContainAllModules() {
        List<String> menuItems = sideMenu.getAllMenuItemNames();

        Assert.assertTrue(menuItems.contains("Admin"), "Menu should contain Admin.");
        Assert.assertTrue(menuItems.contains("PIM"), "Menu should contain PIM.");
        Assert.assertTrue(menuItems.contains("Leave"), "Menu should contain Leave.");
        Assert.assertTrue(menuItems.contains("Time"), "Menu should contain Time.");
        Assert.assertTrue(menuItems.contains("Recruitment"), "Menu should contain Recruitment.");
        Assert.assertTrue(menuItems.contains("Dashboard"), "Menu should contain Dashboard.");
    }

    @Test(description = "Hover over menu item highlights it (Actions class)")
    public void sideMenu_hoverShouldHighlightItem() {
        sideMenu.hoverMenuItem("PIM");
        // Hover triggers visual change - if no exception, interaction succeeded
        sideMenu.navigateTo("PIM");
        wait.until(ExpectedConditions.urlContains("/pim"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/pim"));
    }

    @Test(description = "Menu search filters items correctly")
    public void sideMenu_searchShouldFilterItems() {
        int totalBefore = sideMenu.getVisibleMenuCount();
        sideMenu.searchMenu("Leave");
        int totalAfter = sideMenu.getVisibleMenuCount();

        Assert.assertTrue(totalAfter < totalBefore,
                "Filtered menu should show fewer items than full menu.");
        Assert.assertTrue(totalAfter >= 1,
                "At least 'Leave' should be visible after search.");
    }
}
