package com.ilcarro.pages;

import com.ilcarro.pages.core.BasePage;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }
        @FindBy(css = "input[type='email']" )
    WebElement emailInput;
    @FindBy(css = "input[type='password']")
    WebElement passwordInput;
    public LoginPage enterData(String email, String password) {
        type(emailInput,email);
        type(passwordInput,password);
        return this;
    }
        @FindBy(css = "button[type='submit']")
        WebElement loginButton;
    public LoginPage clickOnYalla() {
        click(loginButton);
        return this;
    }
@FindBy(css = "h3")
WebElement successMessage;
    public LoginPage verifyMessage(String message) {
        assert shouldHaveText(successMessage,message,5);
        return this;
    }
}
