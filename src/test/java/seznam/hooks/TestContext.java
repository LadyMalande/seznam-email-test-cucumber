package seznam.hooks;

import org.openqa.selenium.WebDriver;

public class TestContext {
    private WebDriver driver;

    public TestContext() {
        // public zero-argument constructor required by PicoContainer
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }
}
