package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends Utility {

    public CheckoutPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h1[text()='Checkout']")
    WebElement checkoutHeading;

    @FindBy(xpath = "//h2[text()='New Customer']")
    WebElement newCustomerText;

    @FindBy(xpath = "//input[@value='guest']")
    WebElement guestCheckoutRadio;

    @FindBy(id = "button-account")
    WebElement continueAfterGuestButton;

    @FindBy(id = "input-payment-firstname")
    WebElement firstNameField;

    @FindBy(id = "input-payment-lastname")
    WebElement lastNameField;

    @FindBy(id = "input-payment-email")
    WebElement emailField;

    @FindBy(id = "input-payment-telephone")
    WebElement telephoneField;

    @FindBy(id = "input-payment-address-1")
    WebElement addressField;

    @FindBy(id = "input-payment-city")
    WebElement cityField;

    @FindBy(id = "input-payment-postcode")
    WebElement postcodeField;

    @FindBy(id = "input-payment-country")
    WebElement countryDropdown;

    @FindBy(id = "input-payment-zone")
    WebElement regionDropdown;

    @FindBy(id = "button-guest")
    WebElement continueBillingButton;

    @FindBy(name = "comment")
    WebElement orderComments;

    @FindBy(name = "agree")
    WebElement termsCheckbox;

    @FindBy(id = "button-payment-method")
    WebElement continuePaymentButton;

    @FindBy(xpath = "//div[@class='alert alert-danger alert-dismissible']")
    WebElement paymentWarningMessage;

    // ---------------- Methods ----------------
    public String getCheckoutHeading() {
        return getTextFromElement(checkoutHeading);
    }

    public String getNewCustomerText() {
        return getTextFromElement(newCustomerText);
    }

    public void selectGuestCheckout() {
        clickOnElement(guestCheckoutRadio);
    }

    public void clickOnContinueAfterGuest() {
        clickOnElement(continueAfterGuestButton);
    }

    public void enterFirstName(String text) {
        sendTextToElement(firstNameField, text);
    }

    public void enterLastName(String text) {
        sendTextToElement(lastNameField, text);
    }

    public void enterEmail(String text) {
        sendTextToElement(emailField, text);
    }

    public void enterTelephone(String text) {
        sendTextToElement(telephoneField, text);
    }

    public void enterAddress(String text) {
        sendTextToElement(addressField, text);
    }

    public void enterCity(String text) {
        sendTextToElement(cityField, text);
    }

    public void enterPostcode(String text) {
        sendTextToElement(postcodeField, text);
    }

    public void selectCountry(String country) {
        selectByVisibleTextFromDropDown(countryDropdown, country);
    }

    public void selectRegion(String region) {
        selectByVisibleTextFromDropDown(regionDropdown, region);
    }

    public void clickOnContinueBilling() {
        clickOnElement(continueBillingButton);
    }

    public void addOrderComments(String text) {
        sendTextToElement(orderComments, text);
    }

    public void tickTermsAndConditions() {
        clickOnElement(termsCheckbox);
    }

    public void clickOnContinuePayment() {
        clickOnElement(continuePaymentButton);
    }

    public String getPaymentWarningMessage() {
        return getTextFromElement(paymentWarningMessage);
    }
}