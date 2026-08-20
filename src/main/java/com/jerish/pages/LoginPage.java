package com.jerish.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPage extends BasePage {

    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginBtn = By.cssSelector("button[type='submit'], button.oxd-button");

    private final By loginFormMarker = By.cssSelector("form");
    private final By invalidCredsMsg = By.cssSelector(".oxd-alert-content-text");
    private final By requiredValidationTexts = By.xpath("//span[normalize-space()='Required']");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Override
    public boolean isLoaded() {
        return waitForVisible(loginFormMarker) != null
                && wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/auth/login"),
                    ExpectedConditions.urlMatches(".*/login.*")
                ));
    }

    public void login(String user, String pass) {
        waitForVisible(username).clear();
        driver.findElement(username).sendKeys(user);

        waitForVisible(password).clear();
        driver.findElement(password).sendKeys(pass);

        waitForClickable(loginBtn).click();
    }

    public void clickLogin() {
        waitForClickable(loginBtn).click();
    }

    public String getInvalidCredentialsMessage() {
        try {
            WebElement el = waitForVisible(invalidCredsMsg);
            return el.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public int countRequiredValidationMessages() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            List<WebElement> els = shortWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(requiredValidationTexts));
            return els.size();
        } catch (Exception e) {
            return 0;
        }
    }
}