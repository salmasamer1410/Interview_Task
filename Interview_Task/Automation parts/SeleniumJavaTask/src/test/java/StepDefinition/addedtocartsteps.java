package StepDefinition;
import Pages.CartPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import Pages.HomePage;
import Utils.driverhelper;
import Utils.datareader;
import org.openqa.selenium.WebDriver;

public class addedtocartsteps {
    WebDriver driver = driverhelper.getDriver();
    HomePage homePage = new HomePage(driver);
    CartPage cart = new CartPage(driver);
    @When("user adds all items from json to cart")
    public void user_adds_all_items_from_json_to_cart() {
        datareader.getItems().forEach(itemNode -> {
            String item = itemNode.asText();
            homePage.searchProduct(item);
            homePage.addToCart();
        });
    }

    @Then("verify cart has three products from json")
  //  @Step("Verify cart has 3 products")
    public void verify_cart_has_three_products_from_json() {
        cart.ItemsCount(3);
        driverhelper.quitDriver();
    }
}
