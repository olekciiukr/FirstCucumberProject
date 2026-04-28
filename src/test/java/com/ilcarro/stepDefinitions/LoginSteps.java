package com.ilcarro.stepDefinitions;
import com.ilcarro.pages.HomePage;
import com.ilcarro.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

import static com.ilcarro.pages.core.BasePage.driver;

public class LoginSteps {
    LoginPage login;


    @And("User clicks on Login link")
    public void user_clicks_on_Login_link(){
        new HomePage(driver).clickOnLoginLink();

    }
    @And("User enters correct data")
    public void user_enters_correct_data(){
        login = new LoginPage(driver);
        login.enterData("test222@gmail.com","Test12345!");
    }
    @And("User clicks on Yalla button")
    public void click_on_Yalla_button(){
        login.clickOnYalla();
    }
    @Then("User verifies success message is displayed")
    public void verify_Success_Login(){
        login.verifyMessage("You are logged in success");
    }

}
