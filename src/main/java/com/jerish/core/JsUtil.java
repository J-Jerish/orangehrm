// ABOUTME: JavaScriptExecutor utility for operations not possible with standard WebDriver API.
// ABOUTME: Provides scroll, click, attribute read, and element highlight methods.

package com.jerish.core;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JsUtil {

    private final JavascriptExecutor js;

    public JsUtil(WebDriver driver) {
        this.js = (JavascriptExecutor) driver;
    }

    public void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
    }

    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void scrollToTop() {
        js.executeScript("window.scrollTo(0, 0);");
    }

    public void click(WebElement element) {
        js.executeScript("arguments[0].click();", element);
    }

    public String getPageTitle() {
        return (String) js.executeScript("return document.title;");
    }

    public String getAttribute(WebElement element, String attribute) {
        return (String) js.executeScript(
                "return arguments[0].getAttribute(arguments[1]);", element, attribute
        );
    }

    public void highlightElement(WebElement element) {
        js.executeScript(
                "arguments[0].style.border='3px solid red';", element
        );
    }

    public void removeHighlight(WebElement element) {
        js.executeScript(
                "arguments[0].style.border='';", element
        );
    }

    public Object executeScript(String script, Object... args) {
        return js.executeScript(script, args);
    }
}
