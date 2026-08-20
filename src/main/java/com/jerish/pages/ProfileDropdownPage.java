// ABOUTME: Page object for the user profile dropdown in OrangeHRM top bar.
// ABOUTME: Handles dropdown interaction, About modal, and Change Password navigation.

package com.jerish.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;

public class ProfileDropdownPage extends BasePage {

    private final By userDropdown = By.cssSelector(".oxd-userdropdown");
    private final By dropdownMenu = By.cssSelector(".oxd-dropdown-menu");
    private final By dropdownItems = By.cssSelector(".oxd-dropdown-menu a");
    private final By aboutLink = By.xpath("//a[normalize-space()='About']");
    private final By changePasswordLink = By.xpath("//a[normalize-space()='Change Password']");
    private final By supportLink = By.xpath("//a[normalize-space()='Support']");
    private final By logoutLink = By.xpath("//a[normalize-space()='Logout']");

    private final By aboutModal = By.cssSelector(".oxd-dialog-sheet");
    private final By aboutModalTitle = By.cssSelector(".oxd-dialog-sheet .orangehrm-about-title");
    private final By aboutModalClose = By.cssSelector(".oxd-dialog-close-button, .oxd-dialog-close-button-position");

    private final By userName = By.cssSelector(".oxd-userdropdown-name");

    public ProfileDropdownPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Override
    public boolean isLoaded() {
        try {
            return waitForVisible(userDropdown) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public void openDropdown() {
        waitForClickable(userDropdown).click();
        waitForVisible(dropdownMenu);
    }

    public String getDisplayedUserName() {
        return waitForVisible(userName).getText().trim();
    }

    public List<String> getDropdownOptions() {
        openDropdown();
        List<WebElement> items = waitForAllVisible(dropdownItems);
        return items.stream()
                .map(el -> el.getText().trim())
                .collect(Collectors.toList());
    }

    public void clickAbout() {
        openDropdown();
        waitForClickable(aboutLink).click();
    }

    public boolean isAboutModalDisplayed() {
        try {
            return waitForVisible(aboutModal) != null;
        } catch (Exception e) {
            return false;
        }
    }

    public void closeAboutModal() {
        waitForClickable(aboutModalClose).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(aboutModal));
    }

    public void clickChangePassword() {
        openDropdown();
        waitForClickable(changePasswordLink).click();
    }

    public void clickSupport() {
        openDropdown();
        waitForClickable(supportLink).click();
    }
}
