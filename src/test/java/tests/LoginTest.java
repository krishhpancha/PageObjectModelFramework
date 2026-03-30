package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

import java.util.Properties;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

        Properties prop = ConfigReader.getProperties();

        LoginPage login = new LoginPage(driver);

        login.enterUsername(prop.getProperty("username"));
        login.enterPassword(prop.getProperty("password"));
        login.clickLogin();
    }
}