package com.iddx;

import com.iddx.constant.GlobalConstant;
import com.iddx.utils.FindByDynamic;
import lombok.extern.java.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.lang.reflect.Field;
import java.time.Duration;
import java.util.List;

@Log
public class BaseObject{
    protected final WebDriver webDriver;
    protected final WebDriverWait webDriverWait;

    protected BaseObject(){
        this.webDriver = BaseTest.getDriver();
        this.webDriverWait = new WebDriverWait(webDriver, Duration.ofMillis(GlobalConstant.TIMEOUT));
        initObjects();
    }

    private void initObjects() {
        for (Class<?> c = getClass(); c != BasePage.class; c = c.getSuperclass()) {
            for (Field field : c.getDeclaredFields()) {
                FindByDynamic annotation = field.getAnnotation(FindByDynamic.class);
                if (annotation == null) continue;

                if (field.getType() != String.class) {
                    throw new IllegalStateException("@FindByDynamic field '" + field.getName() + "' must be a String");
                }
                try {
                    field.setAccessible(true);
                    field.set(this, annotation.xpath());
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Cannot set field " + field.getName(), e);
                }
            }
        }
    }

    protected WebElement element(String xpath, Object... args) {
        By locator = By.xpath(String.format(xpath, args));
        return webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected List<WebElement> elements(String xpath, Object... args) {
        return webDriver.findElements(By.xpath(String.format(xpath, args)));
    }
}
