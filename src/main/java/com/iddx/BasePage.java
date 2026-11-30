package com.iddx.test.pageaction;

import com.iddx.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;


import lombok.extern.java.Log;

@Log
public class BasePage extends BaseTest {

    public void openPage(String url){

    }

    public boolean verifyIfVisible(String xpathUrl) {
        boolean isPresent = false;
        try {
            WebElement element = webDriver.findElement(By.xpath(xpathUrl));
            isPresent = element.isDisplayed();

            log.info("\n[verifyIfVisible] Element is visible." + element);
        } catch (NoSuchElementException e) {
            log.info("[verifyIfVisible] Caught error: "+ e.getMessage() + "\n");
        }
        return isPresent;
    }
}
