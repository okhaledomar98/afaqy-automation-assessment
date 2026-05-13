package com.afaqy.automation.core;

import com.afaqy.automation.config.ConfigReader;
import com.afaqy.automation.enums.BrowserType;
import com.afaqy.automation.pages.HomePage;
import com.afaqy.automation.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;

public abstract class BaseTest {

    protected WebDriver driver;
    protected HomePage   homePage;

    private static final Logger log = LogManager.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional String browser) {
        String browserName = (browser != null && !browser.isBlank())
                ? browser
                : ConfigReader.get("browser", "chrome");

        DriverFactory.initDriver(BrowserType.fromString(browserName));
        driver = DriverFactory.getDriver();

        String baseUrl = ConfigReader.get("base.url");
        driver.get(baseUrl);
        log.info("Browser launched: {} | URL: {}", browserName, baseUrl);

        homePage = new HomePage(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            log.error("FAILED: {}", result.getName(), result.getThrowable());
            ScreenshotUtils.captureAndAttach(driver, result.getName());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            log.info("PASSED: {}", result.getName());
        } else {
            log.warn("SKIPPED: {}", result.getName());
        }

        DriverFactory.quitDriver();
        log.info("Browser closed after: {}", result.getName());
    }
}
