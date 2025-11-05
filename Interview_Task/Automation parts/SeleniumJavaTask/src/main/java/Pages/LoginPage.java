package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void login(String mobile, String password) {
        try {
            By loginButton = By.xpath("/html/body/vf-root/main/vf-flexible-banner/div/div/div/div/div[2]/p");
            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

            WebElement mobileInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"username\"]")));
            mobileInput.clear();
            mobileInput.sendKeys(mobile);

            WebElement passInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"password\"]")));
            passInput.clear();
            passInput.sendKeys(password);

            WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"submitBtn\"]")));
            submitBtn.click();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Login failed");
        }
    }
}
