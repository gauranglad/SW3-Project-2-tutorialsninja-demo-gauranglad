package com.tutorialsninja.pages;

import com.tutorialsninja.utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends Utility {

    @FindBy(xpath = "//ul[@class='nav navbar-nav']/li/a")
    List<WebElement> topMenuList;

    @FindBy(xpath = "//h2[normalize-space()='Desktops']")
    WebElement headingText;

    @FindBy(xpath = "//h2[normalize-space()='Laptops & Notebooks']")
    WebElement laptopHeading;

    @FindBy(xpath = "//h2[normalize-space()='Components']")
    WebElement componentHeading;

    public void hoverAndClickSubMenu(String menuName, String subMenuName) {

        // Hover main menu
        WebElement menu = driver.findElement(
                By.xpath("//a[normalize-space()='" + menuName + "']")
        );
        waitForVisible(menu);
        mouseHoverToElement(menu);


        // Click submenu
        WebElement submenu = driver.findElement(
                By.xpath("//a[normalize-space()='" + subMenuName + "']")
        );
        waitForClickable(submenu);
        submenu.click();
    }

    public String headingText(){
        return getTextFromElement(headingText);
    }

    public String laptopHeadingText(){
        return getTextFromElement(laptopHeading);
    }
    public String componentHeadingText(){
        return getTextFromElement(componentHeading);
    }
}
