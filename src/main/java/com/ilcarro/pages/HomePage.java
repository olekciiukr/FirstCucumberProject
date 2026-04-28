package com.ilcarro.pages;

import com.ilcarro.pages.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }
@FindBy(css = "h1")
    WebElement title;
    public HomePage isHomePageTitleDisplaed() {
        assert isElementVisibleTitle(title);
        return this;
    }
@FindBy(css = ".navigation-link[href='/login']")
WebElement loginLink;
    public LoginPage clickOnLoginLink() {
        click(loginLink);
        return new LoginPage(driver);
    }
}
