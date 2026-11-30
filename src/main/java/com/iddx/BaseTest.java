package com.iddx;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.iddx.constant.GlobalConstant;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Properties;

import lombok.extern.java.Log;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.support.ui.WebDriverWait;

@Log
public abstract class BaseTest {
    protected Properties properties;
    protected WebDriver webDriver;
    protected WebDriverWait webDriverWait;

    public BaseTest(){
        this.init();
        this.clear();
    }

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("Driver not started. Did your test extend BaseTest?");
        }
        return driver;
    }


    @Before
    public void init() {
        log.info("STARTING!!");
        ObjectMapper mapper = new ObjectMapper();
        GlobalConfiguration configuration = new GlobalConfiguration();

        try {
            InputStream inputStream = BaseTest.class.getResourceAsStream("/web.json");
            configuration = mapper.readValue(inputStream, GlobalConfiguration.class);
        } catch (Exception err) {
            log.info("Caught err while reading the config file: " + err.getMessage());
            return;
        }
        log.info("Configuration can be configured here: " + configuration.getEnvironmentConfiguration() + configuration.getDriverConfiguration());
        webDriver = new ChromeDriver();
        webDriverWait = new WebDriverWait(webDriver, Duration.ofMillis(GlobalConstant.TIMEOUT));

        DRIVER.set(webDriver);
    }

    @After
    public void clear() {
        WebDriver webDriver = DRIVER.get();

        if (webDriver != null) {
            webDriver.quit();
        }

        log.info("Test Done! Quit!\n");
    }
}