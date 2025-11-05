package Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openHomePage() {
        driver.get("https://eshop.vodafone.com.eg/en/");
    }

    public void selectProduct(String productName) {
        try {
            By productLocator = By.xpath("//*[contains(text(),'" + productName + "')]");
            wait.until(ExpectedConditions.elementToBeClickable(productLocator)).click();

        } catch (Exception e1) {
            try {
                By idLocator = By.xpath("//*[@id='" + productName + "']");
                wait.until(ExpectedConditions.elementToBeClickable(idLocator)).click();

            } catch (Exception e2) {
                List<WebElement> cards = driver.findElements(By.cssSelector("a[href*='/product']"));
                if (!cards.isEmpty())
                    cards.get(0).click();
                else
                    throw new RuntimeException("Product not found using any locator: " + productName);
            }
        }
    }

    public void addToCart() {
        try {
            By addBtn = By.xpath("//*[@class='add-to-cart']");
            wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();
        } catch (Exception e) {
            List<WebElement> buttons = driver.findElements(By.tagName("button"));
            for (WebElement b : buttons) {
                if (b.getText() != null && b.getText().toLowerCase().contains("add")) {
                    b.click();
                    break;
                }
            }
        }
    }
    public void searchProduct(String productName) {
        try {
            By searchInput = By.xpath("//*[@id=\"searchInput\"]");
            WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
            search.clear();
            search.sendKeys(productName);
            search.submit();
        } catch (Exception e) {
            try {
                driver.findElement(By.xpath("//button[@type='submit' or contains(., 'Search')]")).click();
            } catch (Exception ignored) {}
        }
    }

}
