package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LaptopsAndNotebooksPage extends Utility {

//    public LaptopsAndNotebooksPage() {
//        PageFactory.initElements(driver, this);
//    }


    By sortByDropdown = By.id("input-sort");
    By productPrice = By.xpath("//p[@class='price']"); // adjust locator if needed
    By macBookLink = By.linkText("MacBook");

    // Select Sort By
    public void selectSortBy(String text) {
        selectByVisibleTextFromDropDown(sortByDropdown, text);
    }

    // Get price list before sort
    public List<Double> getPriceListBeforeSort() {
        List<WebElement> prices = webElementList(productPrice);
        List<Double> priceList = new ArrayList<>();
        for (WebElement e : prices) {
            String priceText = e.getText().replaceAll("[£,]", "").split(" ")[0];
            priceList.add(Double.parseDouble(priceText));
        }
        return priceList;
    }

    // Get price list after sort (High to Low)
    public List<Double> getPriceListAfterSort() {
        List<Double> prices = getPriceListBeforeSort();
        List<Double> sortedList = new ArrayList<>(prices);
        Collections.sort(sortedList, Collections.reverseOrder());
        return sortedList;
    }

    public void clickOnMacBook() {
        clickOnElement(macBookLink);
    }
//    By showAllLaptops = By.xpath("//a[text()='Show All Laptops & Notebooks']");
@FindBy(xpath = "//a[text()='Show All Laptops & Notebooks']")
    WebElement allLaptopShow;
public void showAllLaptops(){
    clickOnElement(allLaptopShow);
}
}