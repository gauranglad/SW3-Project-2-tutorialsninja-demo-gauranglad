package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import javax.swing.plaf.PanelUI;
import java.util.List;

public class LaptopsAndNotebooksPage extends Utility {
    Actions actions = new Actions(driver);
    @FindBy(xpath = "//select[@id='input-sort']")
    WebElement selectDropdown;

    @FindBy(xpath ="//a[normalize-space()='MacBook']" )
    WebElement macBook;

    public void clickOnMac(){
        clickOnElement(macBook);
    }

    @FindBy(xpath = "//div[@class='col-sm-4']/h1")
    WebElement macTex;

    public String macText(){
       return getTextFromElement(macTex);
    }

    @FindBy(id="button-cart")
    WebElement cartButton;

    public void clickOnCart(){
        clickOnElement(cartButton);
    }

    @FindBy(xpath = "//a[normalize-space()='shopping cart']")
    WebElement cartLink;

    public void clickONCartLink(){
        clickOnElement(cartLink);
    }

    @FindBy (xpath = "//input[@name='quantity")
    WebElement quantity;

    public void quantityData(){
        quantity.clear();
        quantity.sendKeys("2");
    }

    @FindBy(xpath = "//button[@data-original-title='Update']")
    WebElement update;

    public void clickOnUpdate(){
        clickOnElement(update);
    }

    @FindBy(xpath = "//tbody//tr//td[6]")
    WebElement totalAmount;

    public void amountTotal(){
        getTextFromElement(totalAmount);
    }

    @FindBy(xpath = "//div[@class='caption']/h4/a")
    List<WebElement> productTitle;

    public List<WebElement> listOfProduct() {
        return productTitle;
    }

    public void selectDropdown(String options) {
        Select select = new Select(selectDropdown);
        List<WebElement> allOption = select.getOptions();
        for (WebElement option : allOption) {
            if (option.getText().contains(options)) {
                option.click();
                break;
            }
        }
    }

}
