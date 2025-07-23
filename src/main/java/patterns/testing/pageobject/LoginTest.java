package patterns.testing.pageobject;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

class LoginTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("http://localhost:8080/login");
    }

    @Test
    void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("admin");
        loginPage.enterPassword("password");
        loginPage.clickLogin();

        HomePage homePage = new HomePage(driver);
        Assertions.assertTrue(homePage.isWelcomeMessageDisplayed());
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
