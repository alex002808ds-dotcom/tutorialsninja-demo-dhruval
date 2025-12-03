package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage extends Utility {

    public ShoppingCartPage() {
        PageFactory.initElements(driver, this);
    }

    // *************** Locators ***************

    @FindBy(xpath = "//h1[contains(text(),'Shopping Cart')]")
    WebElement shoppingCartHeading;

    @FindBy(xpath = "//table//td[@class='text-left']/a")
    WebElement productName;

    @FindBy(xpath = "//div[@class='pull-right']//a[contains(text(),'Checkout')]")
    WebElement checkoutButton;


    // *************** Action Methods ***************

    public String getShoppingCartText() {
        return getTextFromElement(shoppingCartHeading);
    }

    public String getProductName() {
        return getTextFromElement(productName);
    }

    public void clickCheckoutButton() {
        clickOnElement(checkoutButton);
    }

}
