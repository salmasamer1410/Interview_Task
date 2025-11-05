package StepDefinition;

import io.cucumber.java.en.When;
import Pages.LoginPage;
import Utils.driverhelper;
import Utils.datareader;
import org.openqa.selenium.WebDriver;

public class loginsteps {

    WebDriver driver = driverhelper.getDriver();
    LoginPage loginPage = new LoginPage(driver);

    @When("user logges in to the website")
    public void user_logs_in() {
        loginPage.login(datareader.getLoginMobile(), datareader.getLoginPassword());
    }
}
