package com.jerish.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage extends BasePage {

    private final By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");
    private final By userDropdown = By.cssSelector(".oxd-userdropdown, .oxd-topbar-header-userarea");
    private final By logoutLink = By.xpath("//a[normalize-space()='Logout' or normalize-space()='Sign out']");

    public DashboardPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Override
    public boolean isLoaded() {
        boolean headerVisible = waitForVisible(dashboardHeader) != null;
        boolean urlOk = wait.until(ExpectedConditions.urlContains("/dashboard"));
        return headerVisible && urlOk;
    }

    private void openUserDropdown() {
        int attempts = 0;
        while (attempts < 2) {
            try {
                waitForClickable(userDropdown).click();
                waitForVisible(logoutLink);
                return;
            } catch (StaleElementReferenceException e) {
                attempts++;
            }
        }
        waitForClickable(userDropdown).click();
        waitForVisible(logoutLink);
    }

    public LoginPage logout() {
        openUserDropdown();
        waitForClickable(logoutLink).click();

        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("/auth/login"),
                ExpectedConditions.urlMatches(".*/login.*")
        ));

        return new LoginPage(driver, wait);
    }
}