package com.praktikum.testing.otomation;

import com.praktikum.testing.otomation.BaseTest;
import com.praktikum.testing.otomation.pages.HomePage;
import com.praktikum.testing.otomation.pages.ProductPage;
import org.openqa.selenium.NoSuchElementException;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductDetailsTest extends BaseTest {

    // =================================================
    // TC_PRODUCT_001 - POSITIVE
    // View product detail successfully
    // =================================================
    @Test
    public void testViewProductDetailsSuccessfully() throws InterruptedException {

        test = extent.createTest("TC_PRODUCT_001 - View product detail successfully");

        HomePage homePage = new HomePage(driver);
        homePage.selectPhonesCategory();
        test.info("Memilih kategori Phones");

        Thread.sleep(1000); // tetap dipertahankan sesuai kode asli
        homePage.clickFirstProduct();
        test.info("Klik produk pertama");

        ProductPage productPage = new ProductPage(driver);

        Assert.assertTrue(
                productPage.getProductName().length() > 0,
                "Product name tidak tampil"
        );
        test.pass("Nama produk berhasil ditampilkan");

        Assert.assertTrue(
                productPage.getProductPrice().contains("$"),
                "Product price tidak tampil"
        );
        test.pass("Harga produk berhasil ditampilkan");
    }

    // =================================================
    // TC_PRODUCT_002 - NEGATIVE
    // View product detail without selecting product
    // =================================================
    @Test
    public void testViewProductDetailsWithoutSelectingProduct() {

        test = extent.createTest("TC_PRODUCT_002 - View product detail without selecting product");

        try {
            ProductPage productPage = new ProductPage(driver);
            productPage.getProductName();

            Assert.fail("Product detail seharusnya tidak tampil");
        } catch (NoSuchElementException e) {
            test.pass("Product detail tidak tampil sesuai expected");
            Assert.assertTrue(true, "Product detail tidak tampil sesuai expected");
        }
    }
}
