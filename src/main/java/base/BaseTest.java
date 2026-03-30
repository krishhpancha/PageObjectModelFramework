package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import utils.ConfigReader;

import java.util.Properties;
import java.time.Duration;

public class BaseTest {

    public static WebDriver driver;
    Properties prop;

    @BeforeMethod
    public void setup() {

        prop = ConfigReader.getProperties();

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get(prop.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null){
            driver.quit();
        }
    }
}