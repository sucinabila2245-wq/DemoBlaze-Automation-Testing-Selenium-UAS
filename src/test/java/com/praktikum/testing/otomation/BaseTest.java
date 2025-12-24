package com.praktikum.testing.otomation;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.praktikum.testing.otomation.utils.ExtentReportManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;

    @BeforeMethod
    public void setUp() {
        // Inisialisasi Extent Report
        extent = ExtentReportManager.getExtentReport();

        // Setup WebDriver
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.demoblaze.com");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        // Logging hasil test ke Extent Report
        if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test berhasil dijalankan");
        } else if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test gagal dijalankan");
            test.log(Status.FAIL, result.getThrowable());
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test dilewati");
        }

        // Tutup browser
        if (driver != null) {
            driver.quit();
        }

        // Generate ExtentReport HTML
        extent.flush();
    }
}
