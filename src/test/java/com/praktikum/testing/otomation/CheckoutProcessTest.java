package com.praktikum.testing.otomation;

import com.praktikum.testing.otomation.BaseTest;
import com.praktikum.testing.otomation.pages.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutProcessTest extends BaseTest {

    // =================================================
    // TC_PURCHASE_001 - POSITIVE
    // Purchase product with valid login and valid data
    // =================================================
    @Test
    public void testPurchaseProductSuccessfully() {

        test = extent.createTest("TC_PURCHASE_001 - Purchase product successfully");

        HomePage homePage = new HomePage(driver);
        homePage.clickLoginMenu();
        test.info("Klik menu login");

        // ===== Login (VALID USER) =====
        LoginPage loginPage = new LoginPage(driver);
        loginPage.inputUsername("Suci UAS");
        loginPage.inputPassword("123453");
        loginPage.clickLoginButton();
        test.info("Login dengan user valid");

        // ===== Select Product =====
        homePage.selectPhonesCategory();
        homePage.clickFirstProduct();
        test.info("Memilih produk pertama dari kategori Phones");

        // ===== Product Page =====
        ProductPage productPage = new ProductPage(driver);
        productPage.clickAddToCart();
        test.info("Klik Add to Cart");

        // ✅ WAIT ALERT "Product added"
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        test.info("Alert 'Product added' muncul dan dikonfirmasi");

        // ===== Cart =====
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        test.info("Membuka halaman cart");

        // ===== Place Order =====
        cartPage.clickPlaceOrder();
        test.info("Klik Place Order");

        // ===== Checkout =====
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillPurchaseForm(
                "Suci",
                "Indonesia",
                "Bandung",
                "123456789",
                "12",
                "2025"
        );
        checkoutPage.clickPurchase();
        test.info("Mengisi form pembelian dan klik Purchase");

        // ===== Validation =====
        Assert.assertEquals(
                checkoutPage.getSuccessMessage(),
                "Thank you for your purchase!"
        );
        test.pass("Pesan sukses pembelian berhasil divalidasi");

        checkoutPage.clickOkAfterPurchase();
    }

    // =================================================
    // TC_PURCHASE_002 - NEGATIVE
    // Purchase with invalid login
    // =================================================
    @Test
    public void testPurchaseWithInvalidLogin() {

        test = extent.createTest("TC_PURCHASE_002 - Purchase with invalid login");

        HomePage homePage = new HomePage(driver);
        homePage.clickLoginMenu();
        test.info("Klik menu login");

        // ===== Login (INVALID USER) =====
        LoginPage loginPage = new LoginPage(driver);
        loginPage.inputUsername("salah");
        loginPage.inputPassword("salah123");
        loginPage.clickLoginButton();
        test.info("Login dengan user tidak valid");

        // ✅ WAIT ALERT ERROR LOGIN
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String alertText = alert.getText();
        alert.accept();
        test.info("Alert login error muncul: " + alertText);

        Assert.assertEquals(alertText, "Wrong password.");
        test.pass("Validasi pesan error login berhasil");
    }
}
