package com.praktikum.testing.otomation;

import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.LoginPage;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserLoginTest extends BaseTest {

    // =================================================
    // TC_LOGIN_001 - POSITIVE
    // Login with valid username and password
    // =================================================
    @Test
    public void testLoginWithValidCredentials() throws InterruptedException {

        test = extent.createTest("TC_LOGIN_001 - Login with valid credentials");

        HomePage homePage = new HomePage(driver);
        homePage.clickLoginMenu();
        test.info("Klik menu login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.inputUsername("Suci UAS");
        loginPage.inputPassword("123453");
        loginPage.clickLoginButton();
        test.info("Input username dan password valid");

        Thread.sleep(2000); // dipertahankan sesuai kode asli

        // Validasi login berhasil (welcome text tampil)
        String welcomeText = loginPage.getWelcomeText();
        Assert.assertTrue(
                welcomeText.contains("Welcome"),
                "Login gagal, welcome text tidak tampil"
        );
        test.pass("Login berhasil, welcome text tampil");
    }

    // =================================================
    // TC_LOGIN_002 - NEGATIVE
    // Login with invalid username or password
    // =================================================
    @Test
    public void testLoginWithInvalidCredentials() throws InterruptedException {

        test = extent.createTest("TC_LOGIN_002 - Login with invalid credentials");

        HomePage homePage = new HomePage(driver);
        homePage.clickLoginMenu();
        test.info("Klik menu login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.inputUsername("salah");
        loginPage.inputPassword("salah123");
        loginPage.clickLoginButton();
        test.info("Input username dan password tidak valid");

        Thread.sleep(2000); // dipertahankan sesuai kode asli

        // Validasi alert error muncul
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();
        test.info("Alert error muncul: " + alertText);

        Assert.assertTrue(
                alertText.contains("Wrong password"),
                "Alert error login tidak sesuai"
        );
        test.pass("Validasi alert error login berhasil");
    }
}
