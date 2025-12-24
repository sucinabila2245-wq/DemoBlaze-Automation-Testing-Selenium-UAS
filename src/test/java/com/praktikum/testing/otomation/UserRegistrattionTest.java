package com.praktikum.testing.otomation;

import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.RegistrationPage;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserRegistrattionTest extends BaseTest {
    // =================================================
    // TC_REGISTER_001 - POSITIVE
    // Register with valid username and password
    // =================================================
    @Test
    public void testRegisterWithValidData() throws InterruptedException {

        test = extent.createTest("TC_REGISTER_001 - Register with valid data");

        HomePage homePage = new HomePage(driver);
        homePage.clickSignUpMenu();
        test.info("Klik menu Sign Up");

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.inputUsername("Suci UAS");
        registrationPage.inputPassword("123453");
        registrationPage.clickSignUpButton();
        test.info("Input data registrasi valid");

        Thread.sleep(2000);

        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();
        test.info("Alert muncul: " + alertText);

        Assert.assertTrue(
                alertText.contains("Sign up successful"),
                "Registrasi gagal"
        );
        test.pass("Registrasi berhasil");
    }

    // =================================================
    // TC_REGISTER_002 - NEGATIVE
    // Register with empty username
    // =================================================
    @Test
    public void testRegisterWithEmptyUsername() throws InterruptedException {

        test = extent.createTest("TC_REGISTER_002 - Register with empty username");

        HomePage homePage = new HomePage(driver);
        homePage.clickSignUpMenu();
        test.info("Klik menu Sign Up");

        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.inputUsername("");
        registrationPage.inputPassword("12345");
        registrationPage.clickSignUpButton();
        test.info("Input username kosong");

        Thread.sleep(2000);

        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        alert.accept();
        test.info("Alert muncul: " + alertText);

        Assert.assertTrue(
                alertText.contains("Please fill out Username and Password"),
                "Alert error field kosong tidak sesuai"
        );
        test.pass("Validasi alert field kosong berhasil");
    }
}