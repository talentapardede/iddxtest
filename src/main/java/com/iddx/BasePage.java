package com.iddx;

import com.iddx.constant.GlobalConstant;
import org.openqa.selenium.*;


import lombok.extern.java.Log;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

@Log
public class BasePage extends BaseObject {
    protected By toBy(String xpath, Object... args) {
        return By.xpath(String.format(xpath, args));
    }

    protected WebElement getElement(String xpath, Object... args) {
        By locator = toBy(xpath, args);

        try {
            return webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            log.info("[findElement] element not visible: " + locator);
            throw e;
        }
    }

    protected List<WebElement> getElements(String xpath, Object... args) {
        return webDriver.findElements(toBy(xpath, args));
    }

    protected void click(String xpath, Object... args) {
        By locator = toBy(xpath, args);

        try {
            webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
        } catch (TimeoutException e) {
            log.info("[findElement] element not clickable: " + locator);
            throw e;
        }
    }

    protected void click(WebElement element) {
        webDriverWait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    protected void inputText(String text, String xpath, Object... args) {
        WebElement element = getElement(xpath, args);

        element.clear();
        element.sendKeys(text);
    }

    protected String getText(String xpath, Object... args) {
        return getElement(xpath, args).getText();
    }

    protected boolean verifyIfExist(String xpath, Object... args) {
        return verifyIfExist(GlobalConstant.WAIT_DURATION.DEFAULT, xpath, args);
    }

    protected boolean verifyIfExist(GlobalConstant.WAIT_DURATION wait, String xpath, Object... args) {
        try {
            new WebDriverWait(webDriver, Duration.ofMillis(wait.getTimeout())).until(ExpectedConditions.visibilityOfElementLocated(toBy(xpath, args)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected WebElement scrollToElement(String xpath, Object... args) {
        By locator = toBy(xpath, args);

        try {
            WebElement element = webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element;
        } catch (TimeoutException e) {
            log.info("[findElement] element not visible: " + locator);
            throw e;
        }
    }

    protected WebElement scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) webDriver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
        return element;
    }
}
