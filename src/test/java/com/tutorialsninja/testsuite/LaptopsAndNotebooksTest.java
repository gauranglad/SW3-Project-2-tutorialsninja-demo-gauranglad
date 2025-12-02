package com.tutorialsninja.testsuite;

import com.tutorialsninja.pages.DesktopsPage;
import com.tutorialsninja.pages.HomePage;
import com.tutorialsninja.pages.LaptopsAndNotebooksPage;
import com.tutorialsninja.testbase.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class LaptopsAndNotebooksTest extends BaseTest {

    HomePage homePage;
    LaptopsAndNotebooksPage laptopsAndNotebooksPage;

    @BeforeMethod(alwaysRun = true)
    public void init() {
        homePage = new HomePage();
        laptopsAndNotebooksPage = new LaptopsAndNotebooksPage();
    }

    @Test(groups = {"sanity","regression"})
    public void verifyProductsPriceDisplayHighToLowSuccessfully(){
        homePage.hoverAndClickSubMenu("Desktops", "Show AllDesktops");
        laptopsAndNotebooksPage.selectDropdown("Price (High > Low)");
        List<String> originalList = new ArrayList<>();
        List<String> sortedList = new ArrayList<>();
        for (WebElement product : laptopsAndNotebooksPage.listOfProduct()) {
            originalList.add(product.getText());
            sortedList.add(product.getText());
        }
        sortedList.sort(String.CASE_INSENSITIVE_ORDER.reversed());
        Assert.assertEquals(sortedList, originalList, "Product are not in descending order as per requirement");
    }

    @Test(groups = {"smoke","regression"})
    public  void verifyThatUserPlaceOrderSuccessfully(){
        homePage.hoverAndClickSubMenu("Desktops", "Show AllDesktops");
        laptopsAndNotebooksPage.selectDropdown("Price (High > Low)");
        laptopsAndNotebooksPage.clickOnMac();
        Assert.assertEquals(laptopsAndNotebooksPage.macText(),"MacBook","Heading not display");
        laptopsAndNotebooksPage.clickOnCart();
        laptopsAndNotebooksPage.clickONCartLink();
        laptopsAndNotebooksPage.quantityData();
        laptopsAndNotebooksPage.clickOnUpdate();
    }
}
