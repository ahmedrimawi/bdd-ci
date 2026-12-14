package qa;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.Assert.assertEquals;

public class LoginSteps {
    private WebDriver driver;
    private LoginPage page;

    @Before
    public void startBrowser() {
        driver = new ChromeDriver();
        page = new LoginPage(driver);
    }

    @Given("I open the login page")
    public void open() {
        page.open();
    }

    @When("I sign in with {string} and {string}")
    public void signIn(String user, String pass) {
        page.signIn(user, pass);
    }

    @Then("the message should be {string}")
    public void checkMessage(String expected) {
        assertEquals(expected, page.message());
    }

    @After
    public void closeBrowser() {
        if (driver != null) driver.quit();
    }
}
