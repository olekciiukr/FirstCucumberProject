package com.ilcarro.stepDefinitions;

import com.ilcarro.pages.HomePage;
import io.cucumber.java.bs.A;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.ilcarro.pages.core.BasePage.driver;

public class HomePageSteps {
    HomePage home;

    @Given("User launches Chrome browser")
    public void launches_chrome_browser(){
        home = new HomePage(driver);
        home.launchBrowser();
    }
    @When("User opens ilcarro HomePage")
    public void user_opens_ilcarro_HomePage(){
        home.openUrl();

    }
    @Then("User verifies HomePage title is displayed")
    public void verifies_HomePage_title(){
       new HomePage(driver).isHomePageTitleDisplaed();
    }
    @And("User close browser")
    public void close_Browser(){
        new HomePage(driver).closeBrowser();
    }
}
