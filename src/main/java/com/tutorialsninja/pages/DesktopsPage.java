package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import javax.swing.plaf.PanelUI;
import javax.xml.xpath.XPath;
import java.util.List;

public class DesktopsPage extends Utility {
    Actions actions = new Actions(driver);
    @FindBy(xpath = "//select[@id='input-sort']")
    WebElement selectDropdown;

    @FindBy(xpath = "//div[@class='caption']/h4/a")
    List<WebElement> productTitle;

    @FindBy(xpath = "//form[@id='form-currency']//button")
    WebElement currencyDropdown;

    @FindBy(xpath = "//button[@name='GBP']")
    WebElement poundSterling;

    @FindBy(xpath = "//a[normalize-space()='HP LP3065']")
    WebElement hplp305;

    @FindBy(xpath = "//div[@class='col-sm-4']/h1")
    WebElement headingHP;

    @FindBy(xpath = "//div[@class='input-group date']//button[@type='button']")
    WebElement date1;

    @FindBy(xpath = "//div[@class='datepicker-days']//tr//th[@class='picker-switch']")
    WebElement date2;

    @FindBy(xpath = "//div[@class='datepicker-days']//th[@class='next'][contains(text(),'›')]")
    WebElement nextButton;

    @FindBy(xpath = "//table[@class='table-condensed']//tr//td")
    WebElement dateSelect;

    @FindBy(id = "button-cart")
    WebElement addToCartButton;

    @FindBy(css = "div.alert-success")
    WebElement message;

    @FindBy(xpath = "//a[normalize-space()='shopping cart']")
    WebElement cartLink;

    @FindBy(xpath = "//body[1]/div[2]/div[1]/div[1]/form[1]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/a[1]")
    WebElement productText;

    @FindBy(xpath = "//td[normalize-space()='Product 21']")
    WebElement classOfProduct;

    @FindBy(xpath = "//body[1]/div[2]/div[1]/div[1]/form[1]/div[1]/table[1]/tbody[1]/tr[1]/td[6]")
    WebElement price;

    public void linkOfCart() {
        clickOnElement(cartLink);
    }

    public String textOfProduct() {
       return getTextFromElement(productText);
    }

    public String productOfClass() {
        return getTextFromElement(classOfProduct);
    }

    public String priceOfProduct() {
        return getTextFromElement(price);
    }

    public String successMessage() {
        String actualText = getTextFromElement(message);
        return actualText = actualText.replace("x", "").trim();
    }

    public void addToCart() {
        clickOnElement(addToCartButton);
    }

    public void datePicker() {
        datePickerMethod(date1, date2, nextButton, dateSelect, "2024", "November", "27");
    }

    public String hpHeading() {
        return getTextFromElement(headingHP);
    }

    public void hpLeptop() {
        clickOnElement(hplp305);
    }

    public void dropdownCurrency() {
        actions.moveToElement(currencyDropdown).click().perform();
    }

    public void sterlingPound() {
        actions.moveToElement(poundSterling).click().perform();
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

    public List<WebElement> listOfProduct() {
        return productTitle;
    }


}
