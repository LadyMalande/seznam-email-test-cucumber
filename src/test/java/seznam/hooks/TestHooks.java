package seznam.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestHooks {
    public WebDriver driver;
    private final TestContext context;

    public TestHooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        
        driver = new ChromeDriver(options);
        context.setDriver(driver); // store driver in shared context
         }

    @After
    public void teardown() {
        if (context.getDriver() != null) {
            context.getDriver().quit();
        }
    }
}