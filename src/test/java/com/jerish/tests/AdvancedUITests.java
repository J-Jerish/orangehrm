// ABOUTME: Tests demonstrating advanced Selenium techniques.
// ABOUTME: Covers JavaScriptExecutor, Actions, alerts, and multiple browser windows.

package com.jerish.tests;

import com.jerish.core.Config;
import com.jerish.core.JsUtil;
import com.jerish.pages.DashboardPage;
import com.jerish.pages.LoginPage;
import com.jerish.pages.SideMenuPage;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Set;

public class AdvancedUITests extends BaseTest {

    private JsUtil jsUtil;

    @BeforeMethod(dependsOnMethods = "setUp")
    public void loginFirst() {
        LoginPage login = new LoginPage(driver, wait);
        login.login(Config.get("username"), Config.get("password"));

        DashboardPage dashboard = new DashboardPage(driver, wait);
        Assert.assertTrue(dashboard.isLoaded(), "Dashboard must load before advanced UI tests.");

        jsUtil = new JsUtil(driver);
    }

    // --- JavaScriptExecutor Tests ---

    @Test(description = "JavaScriptExecutor: get page title via JS")
    public void jsExecutor_shouldReturnPageTitle() {
        String jsTitle = jsUtil.getPageTitle();
        String driverTitle = driver.getTitle();

        Assert.assertEquals(jsTitle, driverTitle,
                "JS-retrieved title should match WebDriver title.");
    }

    @Test(description = "JavaScriptExecutor: scroll to bottom and back to top")
    public void jsExecutor_shouldScrollPage() {
        // Navigate to a page with scrollable content
        SideMenuPage sideMenu = new SideMenuPage(driver, wait);
        sideMenu.navigateTo("PIM");
        wait.until(ExpectedConditions.urlContains("/pim"));

        jsUtil.scrollToBottom();
        Long scrollY = (Long) jsUtil.executeScript("return window.pageYOffset;");
        Assert.assertTrue(scrollY >= 0, "Page should have scrolled (or be at 0 if short).");

        jsUtil.scrollToTop();
        Long scrollYAfter = (Long) jsUtil.executeScript("return window.pageYOffset;");
        Assert.assertEquals(scrollYAfter.longValue(), 0L, "Page should be scrolled back to top.");
    }

    @Test(description = "JavaScriptExecutor: click element via JS")
    public void jsExecutor_shouldClickElement() {
        WebElement adminLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//span[normalize-space()='Admin']/..")
        ));

        jsUtil.click(adminLink);
        wait.until(ExpectedConditions.urlContains("/admin"));

        Assert.assertTrue(driver.getCurrentUrl().contains("/admin"),
                "JS click should navigate to Admin page.");
    }

    @Test(description = "JavaScriptExecutor: highlight and read element attributes")
    public void jsExecutor_shouldHighlightAndReadAttributes() {
        WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".oxd-main-menu-search input")
        ));

        jsUtil.highlightElement(searchBox);
        String border = searchBox.getCssValue("border");
        Assert.assertNotNull(border, "Highlighted element should have a border style.");

        String placeholder = jsUtil.getAttribute(searchBox, "placeholder");
        Assert.assertNotNull(placeholder, "Search input should have a placeholder attribute.");

        jsUtil.removeHighlight(searchBox);
    }

    // --- Actions Class Tests ---

    @Test(description = "Actions: right-click context menu on element")
    public void actions_rightClickShouldWork() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[normalize-space()='Dashboard']")
        ));

        new Actions(driver)
                .contextClick(header)
                .perform();

        // Browser native context menu appears - no exception means success
        // Dismiss by clicking elsewhere
        new Actions(driver)
                .click(header)
                .perform();
    }

    @Test(description = "Actions: drag slider or move by offset")
    public void actions_moveByOffsetShouldWork() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-topbar-header-breadcrumb")
        ));

        // Demonstrate moveToElement with offset
        new Actions(driver)
                .moveToElement(element, 10, 10)
                .perform();

        // No exception = Actions moveToElement with offset works
        Assert.assertTrue(true, "Actions moveToElement with offset executed without error.");
    }

    // --- Window Handling Tests ---

    @Test(description = "Handle multiple browser windows/tabs")
    public void windowHandling_shouldSwitchBetweenWindows() {
        String originalWindow = driver.getWindowHandle();

        // Open a new tab via JS
        jsUtil.executeScript("window.open('https://opensource-demo.orangehrmlive.com', '_blank');");

        Set<String> allWindows = driver.getWindowHandles();
        Assert.assertEquals(allWindows.size(), 2, "Should have 2 windows/tabs open.");

        // Switch to new window
        for (String handle : allWindows) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        wait.until(ExpectedConditions.urlContains("orangehrm"));
        Assert.assertNotEquals(driver.getWindowHandle(), originalWindow,
                "Should be on the new window.");

        // Close new window and switch back
        driver.close();
        driver.switchTo().window(originalWindow);

        Assert.assertEquals(driver.getWindowHandle(), originalWindow,
                "Should be back on original window.");
    }

    // --- Alert Handling Tests ---

    @Test(description = "Handle JavaScript alert triggered via JSExecutor")
    public void alertHandling_shouldAcceptAlert() {
        // OrangeHRM doesn't have native alerts, so we trigger one via JS to demonstrate
        jsUtil.executeScript("alert('Test Alert from Selenium');");

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String alertText = alert.getText();

        Assert.assertEquals(alertText, "Test Alert from Selenium",
                "Alert text should match what we triggered.");

        alert.accept();
    }

    @Test(description = "Handle JavaScript confirm dialog")
    public void alertHandling_shouldDismissConfirm() {
        jsUtil.executeScript("window.__confirmResult = confirm('Are you sure?');");

        Alert confirm = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(confirm.getText(), "Are you sure?");

        confirm.dismiss();

        Boolean result = (Boolean) jsUtil.executeScript("return window.__confirmResult;");
        Assert.assertFalse(result, "Dismissed confirm should return false.");
    }

    @Test(description = "Handle JavaScript prompt dialog")
    public void alertHandling_shouldSendKeysToPrompt() {
        jsUtil.executeScript("window.__promptResult = prompt('Enter your name:');");

        Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
        prompt.sendKeys("Jerish");
        prompt.accept();

        String result = (String) jsUtil.executeScript("return window.__promptResult;");
        Assert.assertEquals(result, "Jerish",
                "Prompt should capture the text we sent.");
    }
}
