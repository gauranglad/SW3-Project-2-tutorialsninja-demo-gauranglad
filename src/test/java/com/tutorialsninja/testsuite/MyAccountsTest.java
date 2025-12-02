package com.tutorialsninja.testsuite;

import com.tutorialsninja.pages.HomePage;
import com.tutorialsninja.pages.LoginPage;
import com.tutorialsninja.pages.MyAccountPage;
import com.tutorialsninja.pages.RegisterPage;
import com.tutorialsninja.testbase.BaseTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MyAccountsTest extends BaseTest {

    private static final Logger log = LoggerFactory.getLogger(MyAccountsTest.class);
    HomePage homePage;
    MyAccountPage myAccountPage;
    RegisterPage registerPage;
    LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void init() {
        homePage = new HomePage();
        myAccountPage = new MyAccountPage();
        registerPage = new RegisterPage();
        loginPage = new LoginPage();
    }

    @Test(groups = {"sanity","regression"})
    public void verifyUserShouldNavigateToRegisterPageSuccessfully() {
        myAccountPage.myAccountLink();
        myAccountPage.selectMyAccountOptions("Register");
        Assert.assertEquals(myAccountPage.registerPageHeading(), "Register Account", "Heading not display as per requirement");
    }

    @Test(groups = {"smoke","regression"})
    public void verifyUserShouldNavigateToLoginPageSuccessfully() {
        myAccountPage.myAccountLink();
        myAccountPage.selectMyAccountOptions("Login");
    }

    @Test(groups = "regression")
    public void verifyThatUserRegisterAccountSuccessfully() {
        myAccountPage.myAccountLink();
        myAccountPage.selectMyAccountOptions("Register");
        registerPage.firstName("Test123");
        registerPage.lastName("TestP");
        registerPage.email(generateRandomEmail());
        registerPage.telNumber("07789874568");
        registerPage.password("Lgaurang@143");
        registerPage.cpassword("Lgaurang@143");
        registerPage.newsLetter();
        registerPage.privacyPolicy();
        registerPage.clickOnContinue();
        Assert.assertEquals(registerPage.messageConfirm(), "Your Account Has Been Created!", "Not display successfully message");
        registerPage.clickOnNext();
        myAccountPage.myAccountLink();
        myAccountPage.selectMyAccountOptions("Logout");
    }

    @Test(groups = "regression")
    public void verifyThatUserShouldLoginAndLogoutSuccessfully() {
        myAccountPage.myAccountLink();
        myAccountPage.selectMyAccountOptions("Login");
        loginPage.enterEmail("user1764221920127@test.com");
        loginPage.enterpassword("Lgaurang@143");
        loginPage.clickLoginButton();
        Assert.assertEquals(loginPage.accountText(), "My Account", "Heading not display as per requirement");
        myAccountPage.myAccountLink();
        myAccountPage.selectMyAccountOptions("Logout");
        Assert.assertEquals(loginPage.accountLogoutText(), "Account Logout", "Message not display after logout");
        loginPage.clickContinueButton();
    }


}
