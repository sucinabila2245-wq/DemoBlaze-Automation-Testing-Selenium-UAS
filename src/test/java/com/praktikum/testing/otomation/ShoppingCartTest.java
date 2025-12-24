package com.praktikum.testing.otomation;

import com.praktikum.testing.otomation.pages.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ShoppingCartTest extends BaseTest {

    // =================================================
    // TC_CART_001 - POSITIVE
    // Add product to cart successfully
    // =================================================
    @Test
    public void testAddProductToCartSuccessfully() {

        test = extent.createTest("TC_CART_001 - Add product to cart successfully");

        HomePage homePage = new HomePage(driver);
        homePage.selectPhonesCategory();
        test.info("Memilih kategori Phones");

        homePage.clickFirstProduct();
        test.info("Klik produk pertama");

        ProductPage productPage = new ProductPage(driver);
        productPage.clickAddToCart();
        test.info("Klik Add to Cart");

        // ✅ WAIT UNTIL ALERT APPEARS
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
        test.info("Alert Add to Cart dikonfirmasi");

        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        test.info("Membuka halaman cart");

        String productNameInCart = cartPage.getProductNameInCart();
        Assert.assertTrue(
                productNameInCart.length() > 0,
                "Produk tidak berhasil ditambahkan ke cart"
        );
        test.pass("Produk berhasil ditambahkan ke cart");
    }

    // =================================================
    // TC_CART_002 - NEGATIVE
    // Remove product from cart
    // =================================================
    @Test
    public void testRemoveProductFromCart() {

        test = extent.createTest("TC_CART_002 - Remove product from cart");

        HomePage homePage = new HomePage(driver);
        homePage.selectPhonesCategory();
        test.info("Memilih kategori Phones");

        homePage.clickFirstProduct();
        test.info("Klik produk pertama");

        ProductPage productPage = new ProductPage(driver);
        productPage.clickAddToCart();
        test.info("Klik Add to Cart");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        test.info("Alert Add to Cart dikonfirmasi");

        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        test.info("Membuka halaman cart");

        cartPage.deleteProductFromCart();
        test.info("Menghapus produk dari cart");

        // Validasi cart kosong (tidak ada produk)
        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Cart seharusnya kosong setelah produk dihapus"
        );
        test.pass("Produk berhasil dihapus dan cart kosong");
    }
}
