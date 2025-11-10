package seznam.steps;


import seznam.Config;
import seznam.hooks.TestContext;
import seznam.pages.LoginPage;
import seznam.pages.InboxPage;
import io.cucumber.java.en.*;

import java.util.Properties;

import static org.assertj.core.api.Assertions.assertThat;


public class LoginSteps {
    //private Webcontext.getDriver() context.getDriver();
    private final TestContext context;
    private LoginPage loginPage;
    private InboxPage inboxPage;

    public LoginSteps(TestContext context) {
        this.context = context;
        loginPage = new LoginPage(context.getDriver());
        inboxPage = new InboxPage(context.getDriver());
    }

    @Given("I am on the Seznam.cz login page")
    public void i_am_on_login_page() {
        context.getDriver().get("https://email.seznam.cz/");
    }

    @When("I enter valid email and password")
    public void i_enter_valid_credentials() {
        loginPage.enterUsername("testingemail12345@seznam.cz");
        loginPage.clickLoginButton();
        String password = System.getenv("TEST_EMAIL_PASSWORD");
        if(password == null){
            Properties props = Config.load();
            password = props.getProperty("TEST_EMAIL_PASSWORD");
            System.out.println("Password from properties: " + password);
        }
        loginPage.enterPassword(password);
    }

    @When("I enter invalid email or password")
    public void i_enter_invalid_credentials() {
        loginPage.enterUsername("testingemail123456@seznam.cz");
        loginPage.clickLoginButton();
        loginPage.enterPassword("wrong_password");
    }

    @And("I click the login button")
    public void i_click_login_button() {
        loginPage.clickLoginButton();
    }

    @Then("I should see my inbox")
    public void i_should_see_my_inbox() {
        assertThat(inboxPage.isInboxDisplayed()).isTrue();
    }

    @Then("I should see an error message")
    public void i_should_see_error_message() {
        assertThat(loginPage.isErrorMessageDisplayed()).isTrue();
    }
}
