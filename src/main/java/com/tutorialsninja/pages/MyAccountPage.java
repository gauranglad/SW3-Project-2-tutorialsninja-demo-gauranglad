package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class MyAccountPage extends Utility {

    @FindBy(xpath = "//span[normalize-space()='My Account']")
    WebElement myAccount;

    @FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a")
    List<WebElement> accountOption;

    @FindBy(xpath = "//h1[normalize-space()='Register Account']")
    WebElement registerPage;


    public String registerPageHeading(){
        return  getTextFromElement(registerPage);
    }
    public void myAccountLink(){
     clickOnElement(myAccount);
    }
    public void selectMyAccountOptions(String option) {
        boolean found = false;
        for (WebElement element : accountOption) {
            String text = element.getText().trim();
            if (text.equalsIgnoreCase(option)) {
                waitForVisible(element);
                element.click();
                found = true;
                break;
            }
        }
    }
}
