package seznam.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    private By usernameField = By.id("login-username");
    private By passwordField = By.id("login-password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By errorMessage = By.className("error");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
        waitExplicitly(2);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
        waitExplicitly(2);
    }

    public void clickLoginButton() {
        driver.findElement(loginButton).click();
        waitExplicitly(2);
    }

    public boolean isErrorMessageDisplayed() {
        waitExplicitly(2);
        return driver.findElements(errorMessage).size() > 0;
    }

    public void waitExplicitly(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
