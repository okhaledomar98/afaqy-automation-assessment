package com.afaqy.automation.core;

import com.afaqy.automation.config.ConfigReader;
import com.afaqy.automation.enums.BrowserType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driverHolder = new ThreadLocal<>();

    private DriverFactory() {}

    public static void initDriver(BrowserType browserType) {
        boolean headless = ConfigReader.getBoolean("headless", false);
        boolean maximize = ConfigReader.getBoolean("maximize.window", true);
        int pageLoad    = ConfigReader.getInt("page.load.timeout", 30);

        WebDriver driver = switch (browserType) {
            case FIREFOX -> {
                FirefoxOptions opts = new FirefoxOptions();
                if (headless) opts.addArguments("--headless");
                yield new FirefoxDriver(opts);
            }
            case EDGE -> {
                EdgeOptions opts = new EdgeOptions();
                if (headless) opts.addArguments("--headless");
                yield new EdgeDriver(opts);
            }
            default -> {
                ChromeOptions opts = new ChromeOptions();
                if (headless) opts.addArguments("--headless=new");
                opts.addArguments("--disable-blink-features=AutomationControlled");
                opts.addArguments("--no-sandbox");
                opts.addArguments("--disable-dev-shm-usage");
                yield new ChromeDriver(opts);
            }
        };

        if (maximize) driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(
                java.time.Duration.ofSeconds(pageLoad));

        driverHolder.set(driver);
    }

    public static WebDriver getDriver() {
        WebDriver driver = driverHolder.get();
        if (driver == null) throw new IllegalStateException("Driver not initialised — call initDriver() first");
        return driver;
    }

    public static void quitDriver() {
        WebDriver driver = driverHolder.get();
        if (driver != null) {
            driver.quit();
            driverHolder.remove();
        }
    }
}
