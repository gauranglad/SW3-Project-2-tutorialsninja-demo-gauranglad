package com.tutorialsninja.testsuite;

import com.tutorialsninja.pages.DesktopsPage;
import com.tutorialsninja.pages.HomePage;
import com.tutorialsninja.testbase.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class DesktopsTest extends BaseTest {

    HomePage homePage;
    DesktopsPage desktopsPage;

    @BeforeMethod(alwaysRun = true)
    public void init() {
        homePage = new HomePage();
        desktopsPage = new DesktopsPage();
    }

    @Test(groups = {"sanity", "regression"})
    public void verifyProductArrangeInAlphabeticalOrder() {
        homePage.hoverAndClickSubMenu("Desktops", "Show AllDesktops");
        desktopsPage.selectDropdown("Name (Z - A)");
        List<String> originalList = new ArrayList<>();
        List<String> sortedList = new ArrayList<>();
        for (WebElement product : desktopsPage.listOfProduct()) {
            originalList.add(product.getText());
            sortedList.add(product.getText());
        }
        sortedList.sort(String.CASE_INSENSITIVE_ORDER.reversed());
        Assert.assertEquals(sortedList, originalList, "Product are not in descending order as per requirement");
    }

    @Test(groups = {"smoke", "regression"})
    public void verifyProductAddedToShoppingCartSuccessfully() {
        homePage.hoverAndClickSubMenu("Desktops", "Show AllDesktops");
        desktopsPage.selectDropdown("Name (A - Z)");
        desktopsPage.dropdownCurrency();
        desktopsPage.sterlingPound();
        desktopsPage.hpLeptop();
        Assert.assertEquals(desktopsPage.hpHeading(), "HP LP3065", "Required heading not match");
        desktopsPage.datePicker();
        desktopsPage.addToCart();
//        Assert.assertEquals(desktopsPage.successMessage(), "Success: You have added HP LP3065 to your shopping cart!", "Message not display");
        desktopsPage.linkOfCart();
        Assert.assertEquals(desktopsPage.textOfProduct(), "HP LP3065", "Not display as per requirement HP LP3065");
        Assert.assertEquals(desktopsPage.productOfClass(), "Product 21", "Not display as per requirement product 21");
        Assert.assertEquals(desktopsPage.priceOfProduct(), "£74.73", "Not display as per requirement £74.73");
    }
}
