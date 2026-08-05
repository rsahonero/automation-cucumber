package com.automation.excercise.stepdefinition;

import com.automation.excercise.page.HomePage;
import com.automation.excercise.page.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static com.automation.excercise.driver.DriverFactory.getDriver;
import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

public class Login {

    private WebDriver driver = getDriver();
    private LoginPage loginPage;
    private HomePage homePage;
    private WebDriverWait wait;

    @Given("The user accesses the Automation Exercise page")
    public void the_user_accesses_the_automation_exercise_page() {
        if(loginPage == null) {
            loginPage = new LoginPage(driver);
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }
        driver.get("https://www.automationexercise.com/login");
        String actualTitle = driver.getTitle();
        assertEquals("Actual title " + actualTitle, "Automation Exercise - Signup / Login", actualTitle);
    }

    @When("The user enters the username")
    public void the_user_enters_the_username() {
        loginPage.enterUsername("testRosi.Automation@gmail.com");
        String actualValue = loginPage.getUsernameField().getAttribute("value");
        assertEquals("Incorrect username","testRosi.Automation@gmail.com",actualValue);
    }

    @When("The user enters the password")
    public void the_user_enters_the_password() {
        loginPage.enterPassword("Password@123");
        String actualValue = loginPage.getPasswordField().getAttribute("value");
        assertEquals("Incorrect password","Password@123",actualValue);
    }

    @Then("I should see the {string} of the logged-in user")
    public void i_should_see_the_of_the_logged_in_user(String text) {
        homePage = loginPage.clickOnLoginButton();
        String accountText = homePage.userAccountLogged();
        assertTrue(accountText.contains(text));

    }

}
