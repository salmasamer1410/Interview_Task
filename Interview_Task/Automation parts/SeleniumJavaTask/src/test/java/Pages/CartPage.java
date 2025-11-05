package Pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
import org.junit.Assert;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void openCart() {
        try {
            By cartXpath = By.xpath("//*[@id=\"sl-nav-bar-img=6\"]");
            wait.until(ExpectedConditions.elementToBeClickable(cartXpath)).click();
        } catch (Exception e) {
        }
    }

    public void ItemsCount(int expectedCount) {
        openCart();
        int Count = 0;
        try {
            Count = driver.findElements(By.xpath("//*[@id=\"sl-nav-bar-btn=4\"]/span")).size();
        } catch (Exception ignored) {}
        try {
            if (Count == 0 || Count < expectedCount) {
                Count = driver.findElements(By.xpath("//*[@id=\"sl-nav-bar-btn=4\"]/span")).size();
            }
        } catch (Exception ignored) {}
        Assert.assertEquals("Cart item count mismatch!", expectedCount, Count);
    }

}
