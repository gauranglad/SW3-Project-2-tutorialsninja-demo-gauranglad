package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends Utility {


    @FindBy(id="input-email")
    WebElement email;

    public void enterEmail(String emailID){
        sendTextToElement(email,emailID);
    }

    @FindBy(id="input-password")
    WebElement password;

    public void enterpassword(String pass){
        sendTextToElement(password,pass);
    }

    @FindBy(xpath = "//input[@value='Login']")
    WebElement loginButton;

    public void clickLoginButton(){
        clickOnElement(loginButton);
    }

    @FindBy (xpath ="//h2[normalize-space()='My Account']")
    WebElement myAccountText;

    public String accountText(){
      return getTextFromElement(myAccountText);
    }

    @FindBy (xpath ="//h1[normalize-space()='Account Logout']")
    WebElement accountLogoutText;

    public String accountLogoutText(){
        return getTextFromElement(accountLogoutText);
    }

    @FindBy(xpath ="//a[@class='btn btn-primary']")
    WebElement continueButton;

    public void clickContinueButton(){
        clickOnElement(continueButton);
    }
}
