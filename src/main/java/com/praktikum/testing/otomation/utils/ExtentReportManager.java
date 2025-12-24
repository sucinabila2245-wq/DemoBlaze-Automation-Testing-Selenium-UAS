package com.praktikum.testing.otomation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentReportManager {

    private static ExtentReports extent;

    private ExtentReportManager() {
        // Prevent object creation
    }

    public static ExtentReports getExtentReport() {

        if (extent == null) {

            String reportDir = System.getProperty("user.dir") + "/test-output";
            String reportPath = reportDir + "/ExtentReport.html";

            // Pastikan folder test-output ada
            File directory = new File(reportDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(reportPath);

            sparkReporter.config().setReportName("Automation Test Report");
            sparkReporter.config().setDocumentTitle("DemoBlaze Automation Testing");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            // Informasi sistem (nilai plus di laporan)
            extent.setSystemInfo("Tester", "Suci Cahya Nabila");
            extent.setSystemInfo("Environment", "DemoBlaze");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("OS", "Windows 11");
        }

        return extent;
    }
}
