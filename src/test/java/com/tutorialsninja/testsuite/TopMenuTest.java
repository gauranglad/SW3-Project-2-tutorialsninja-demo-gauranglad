package com.tutorialsninja.testsuite;

import com.tutorialsninja.pages.HomePage;
import com.tutorialsninja.testbase.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TopMenuTest extends BaseTest {

    HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void init() {
        homePage = new HomePage();
    }

    @Test(groups = {"sanity", "regression"})
    public void verifyUserShouldNavigateToDesktopsPageSuccessfully() {
        homePage.hoverAndClickSubMenu("Desktops", "Show AllDesktops");
        Assert.assertEquals(homePage.headingText(), "Desktops", "Heading not display as per requirement");
    }

    @Test(groups = {"smoke", "regression"})
    public void verifyUserShouldNavigateToLaptopsAndNotebooksPageSuccessfully() {
        homePage.hoverAndClickSubMenu("Laptops & Notebooks", "Show AllLaptops & Notebooks");
        Assert.assertEquals(homePage.laptopHeadingText(), "Laptops & Notebooks", "Laptop heading not displayed as per requirement");
    }

    @Test(groups = "regression")
    public void verifyUserShouldNavigateToComponentsPageSuccessfully() {
        homePage.hoverAndClickSubMenu("Components", "Show AllComponents");
        Assert.assertEquals(homePage.componentHeadingText(), "Components", "Components heading not displayed as per requirement");
    }
}
