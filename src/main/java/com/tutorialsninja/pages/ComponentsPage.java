package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComponentsPage extends Utility {

    public ComponentsPage() {
        PageFactory.initElements(driver, this);
    }

    // **************** Locators ****************

    @FindBy(xpath = "//h2[contains(text(),'Components')]")
    WebElement componentsHeader;

    @FindBy(xpath = "//a[contains(text(),'Monitors')]")
    WebElement monitorsLink;


    // **************** Actions ****************

    public String getComponentsHeaderText() {
        return getTextFromElement(componentsHeader);
    }

    public void clickOnMonitors() {
        mouseHoverToElementAndClick(monitorsLink);
    }

}
