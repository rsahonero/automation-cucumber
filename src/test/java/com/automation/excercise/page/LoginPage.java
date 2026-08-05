package com.automation.excercise.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static com.automation.excercise.driver.DriverFactory.getDriver;

public class LoginPage {

    private WebDriver driver = getDriver();
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @FindBy(name = "email")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(css = ".btn")
    private  WebElement loginBtn;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    public void enterUsername(String username){
        wait.until(ExpectedConditions.visibilityOf(usernameField));
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password){
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        passwordField.sendKeys(password);
    }
    public HomePage clickOnLoginButton(){
        wait.until(ExpectedConditions.visibilityOf(loginBtn));
        loginBtn.click();
        HomePage homePage = new HomePage(driver);
        return new HomePage(driver);
    }

    public WebElement getUsernameField(){
        return usernameField;
    }
    public WebElement getPasswordField(){
        return passwordField;
    }


}
