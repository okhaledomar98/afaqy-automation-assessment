package com.afaqy.automation.utils;

import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);
    private static final String SCREENSHOT_DIR = "screenshots/";

    private ScreenshotUtils() {}

    public static void captureAndAttach(WebDriver driver, String testName) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            // Attach to Allure report
            Allure.addAttachment(
                    "Screenshot - " + testName,
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    "png"
            );

            // Save to disk
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path dir = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(dir);
            Files.write(dir.resolve(testName + "_" + timestamp + ".png"), screenshot);

            log.info("Screenshot saved for: {}", testName);
        } catch (IOException e) {
            log.error("Failed to save screenshot for: {}", testName, e);
        }
    }
}
