package com.praktikum.testing.otomation.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    /**
     * Ambil screenshot dan simpan ke folder test-output/screenshots
     *
     * @param driver   WebDriver
     * @param testName Nama test case
     * @return path screenshot
     */
    public static String takeScreenshot(WebDriver driver, String testName) {

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotName = testName + "_" + timestamp + ".png";

        String screenshotDir = System.getProperty("user.dir")
                + "/test-output/screenshots/";

        String screenshotPath = screenshotDir + screenshotName;

        try {
            // Buat folder jika belum ada
            File dir = new File(screenshotDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Ambil screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File(screenshotPath);

            FileUtils.copyFile(source, destination);

        } catch (IOException e) {
            System.out.println("Gagal mengambil screenshot: " + e.getMessage());
        }

        return screenshotPath;
    }
}
