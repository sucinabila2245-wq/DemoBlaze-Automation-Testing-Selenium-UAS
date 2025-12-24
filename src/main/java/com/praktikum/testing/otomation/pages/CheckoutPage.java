package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ======= Purchase Form Fields =======

    @FindBy(id = "name")
    private WebElement nameField;

    @FindBy(id = "country")
    private WebElement countryField;

    @FindBy(id = "city")
    private WebElement cityField;

    @FindBy(id = "card")
    private WebElement cardField;

    @FindBy(id = "month")
    private WebElement monthField;

    @FindBy(id = "year")
    private WebElement yearField;

    // Purchase button
    @FindBy(xpath = "//button[text()='Purchase']")
    private WebElement purchaseButton;

    // Success message
    @FindBy(xpath = "//h2[text()='Thank you for your purchase!']")
    private WebElement successMessage;

    // OK button after success
    @FindBy(xpath = "//button[text()='OK']")
    private WebElement okButton;

    // ================= ACTIONS =================

    public void fillPurchaseForm(String name, String country, String city,
                                 String card, String month, String year) {

        nameField.sendKeys(name);
        countryField.sendKeys(country);
        cityField.sendKeys(city);
        cardField.sendKeys(card);
        monthField.sendKeys(month);
        yearField.sendKeys(year);
    }

    public void clickPurchase() {
        purchaseButton.click();
    }

    public String getSuccessMessage() {
        return successMessage.getText();
    }

    public void clickOkAfterPurchase() {
        okButton.click();
    }
}
