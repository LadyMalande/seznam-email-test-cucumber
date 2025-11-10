package seznam.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InboxPage {
    private WebDriver driver;

    private By inboxContainer = By.cssSelector(".no-folder");

    public InboxPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isInboxDisplayed() {
        System.out.println("Checking if inbox is displayed. Items found: " + driver.findElements(inboxContainer).size());
        return driver.findElements(inboxContainer).size() > 0;
    }
}
