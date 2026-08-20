// ABOUTME: Page object for OrangeHRM left sidebar navigation menu.
// ABOUTME: Provides methods to navigate between modules and verify menu state.

package com.jerish.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;

public class SideMenuPage extends BasePage {

    private final By menuItems = By.cssSelector(".oxd-main-menu-item");
    private final By menuItemText = By.cssSelector(".oxd-main-menu-item .oxd-text");
    private final By searchInput = By.cssSelector(".oxd-main-menu-search input");
    private final By pageTitle = By.cssSelector(".oxd-topbar-header-breadcrumb .oxd-text--h6");

    public SideMenuPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Override
    public boolean isLoaded() {
        return !getAllMenuItemNames().isEmpty();
    }

    public void navigateTo(String moduleName) {
        By link = By.xpath(
                "//span[contains(@class,'oxd-main-menu-item--name') and normalize-space()='" + moduleName + "']/.."
        );
        waitForClickable(link).click();
    }

    public void hoverMenuItem(String moduleName) {
        By link = By.xpath(
                "//span[contains(@class,'oxd-main-menu-item--name') and normalize-space()='" + moduleName + "']/.."
        );
        WebElement element = waitForVisible(link);
        new Actions(driver).moveToElement(element).perform();
    }

    public String getPageTitle() {
        return waitForVisible(pageTitle).getText().trim();
    }

    public List<String> getAllMenuItemNames() {
        List<WebElement> items = waitForAllVisible(menuItemText);
        return items.stream()
                .map(el -> el.getText().trim())
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());
    }

    public void searchMenu(String keyword) {
        WebElement input = waitForVisible(searchInput);
        input.clear();
        input.sendKeys(keyword);
    }

    public int getVisibleMenuCount() {
        try {
            Thread.sleep(500); // allow filter animation
        } catch (InterruptedException ignored) {}
        List<WebElement> items = driver.findElements(menuItems);
        return (int) items.stream().filter(WebElement::isDisplayed).count();
    }
}
