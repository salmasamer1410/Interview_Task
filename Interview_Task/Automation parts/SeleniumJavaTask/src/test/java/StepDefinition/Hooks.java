package StepDefinition;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import Utils.driverhelper;

public class Hooks {
    private WebDriver driver;

    public Hooks() {
        this.driver = driverhelper.getDriver();
    }

//    @After
//    public void takeScreenshot(Scenario scenario) {
//        if (scenario.isFailed()) {
//            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
//            scenario.attach(screenshot, "image/png", scenario.getName());
//        }
//    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = null;
        try {
            driver = driverhelper.getDriver();
            if (scenario.isFailed()) {
                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
            }
        } catch (Exception e) {
            // ignore
        } finally {
            driverhelper.quitDriver();
        }
    }
}
