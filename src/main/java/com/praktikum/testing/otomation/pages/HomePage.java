package com.praktikum.testing.otomation.pages;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ======= MENU =======

    @FindBy(id = "nava")
    private WebElement homeLogo;

    @FindBy(id = "login2")
    private WebElement loginMenu;

    @FindBy(id = "signin2")
    private WebElement signUpMenu;

    @FindBy(id = "cartur")
    private WebElement cartMenu;

    // ======= CATEGORY =======

    @FindBy(linkText = "Phones")
    private WebElement phonesCategory;

    @FindBy(linkText = "Laptops")
    private WebElement laptopsCategory;

    @FindBy(linkText = "Monitors")
    private WebElement monitorsCategory;

    // ======= PRODUCT =======

    @FindBy(xpath = "(//a[@class='hrefch'])[1]")
    private WebElement firstProduct;

    // ================= ACTIONS =================

    public void clickLoginMenu() {
        loginMenu.click();
    }

    public void clickSignUpMenu() {
        signUpMenu.click();
    }

    public void clickCartMenu() {
        cartMenu.click();
    }

    // ✅ FIX STALE ELEMENT (PHONES)
    public void selectPhonesCategory() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(phonesCategory)).click();
        } catch (StaleElementReferenceException e) {
            wait.until(ExpectedConditions.elementToBeClickable(phonesCategory)).click();
        }
    }

    public void selectLaptopsCategory() {
        laptopsCategory.click();
    }

    public void selectMonitorsCategory() {
        monitorsCategory.click();
    }

    // ✅ FIX STALE ELEMENT (PRODUCT)
    public void clickFirstProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        } catch (StaleElementReferenceException e) {
            wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
        }
    }
}
