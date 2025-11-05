package StepDefinition;

import io.cucumber.java.en.When;
import Pages.HomePage;
import Utils.driverhelper;
import Utils.datareader;
import org.openqa.selenium.WebDriver;

public class searchsteps {
    WebDriver driver = driverhelper.getDriver();
    HomePage homePage = new HomePage(driver);

    @When("user searches for a product from json")
    public void user_searches_for_a_product_from_json() {
        homePage.searchProduct(datareader.getSearchTerm());
    }
}
