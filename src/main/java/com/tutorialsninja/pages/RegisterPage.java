package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends Utility {
    @FindBy(id = "input-firstname")
    WebElement nameFirst;

    public void firstName(String name){
        sendTextToElement(nameFirst,name);
    }

    @FindBy(id = "input-lastname")
    WebElement nameLast;

    public void lastName(String name){
        sendTextToElement(nameLast,name);
    }

    @FindBy(id = "input-email")
    WebElement emailId;

    public void email(String email){
        sendTextToElement(emailId,email);
    }

    @FindBy(id = "input-telephone")
    WebElement numberTel;
    public void telNumber(String telnum){
        sendTextToElement(numberTel,telnum);
    }

    @FindBy(id = "input-password")
    WebElement pass;

    public void password(String passw){
        sendTextToElement(pass,passw);
    }

    @FindBy(id = "input-confirm")
    WebElement cpass;

    public void cpassword(String cpassw){
        sendTextToElement(cpass,cpassw);
    }

    @FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='newsletter']")
    WebElement news;

    public void newsLetter(){
        clickOnElement(news);
    }

    @FindBy(name = "agree")
    WebElement policy;

    public void privacyPolicy(){
        clickOnElement(policy);
    }

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement buttonContinue;

    public void clickOnContinue(){
        clickOnElement(buttonContinue);
    }

    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement confirmMessage;

    public String messageConfirm(){
        return getTextFromElement(confirmMessage);
    }

    @FindBy(xpath = "//a[@class='btn btn-primary']")
    WebElement nextContinue;

    public void clickOnNext(){
        clickOnElement(nextContinue);
    }
}
