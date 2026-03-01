package automationfc.vn;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Topic_01_Environment {
    private WebDriver driver;
    @Test
    public void TC_01() {
        driver = new ChromeDriver();
        driver.quit();
    }
}
