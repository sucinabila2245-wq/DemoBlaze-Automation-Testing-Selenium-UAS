package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "cartur")
    private WebElement cartMenu;

    @FindBy(xpath = "//tr[@class='success']/td[2]")
    private WebElement productNameInCart;

    @FindBy(xpath = "//a[text()='Delete']")
    private WebElement deleteButton;

    @FindBy(xpath = "//button[text()='Place Order']")
    private WebElement placeOrderButton;

    public void openCart() {
        cartMenu.click();
    }

    public String getProductNameInCart() {
        return productNameInCart.getText();
    }

    public void deleteProductFromCart() {
        deleteButton.click();
    }

    public void clickPlaceOrder() {
        placeOrderButton.click();
    }

    // ✅ METHOD PALING PENTING (FIX UTAMA)
    public boolean isCartEmpty() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.invisibilityOf(productNameInCart));
    }
}
