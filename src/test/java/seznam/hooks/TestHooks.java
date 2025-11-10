package seznam.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestHooks {
    public WebDriver driver;
    private final TestContext context;

    public TestHooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        //driver = new ChromeDriver(new ChromeOptions().addArguments("--headless"));
        driver.manage().window().maximize();
        context.setDriver(driver); // store driver in shared context
         }

    @After
    public void teardown() {
        if (context.getDriver() != null) {
            context.getDriver().quit();
        }
    }
}