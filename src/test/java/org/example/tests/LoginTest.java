package org.example.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.LoginPage;
import org.example.pages.SecurePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateTo("https://the-internet.herokuapp.com/login");
    }

    @Test
    public void successfulLoginShowsSecurePage() {
        loginPage.loginWith("tomsmith", "SuperSecretPassword!");

        SecurePage securePage = new SecurePage(driver);
        String message = securePage.getFlashMessage();

        assertTrue(message.contains("You logged into a secure area"));
    }

    @Test
    public void invalidLoginShowsErrorMessage() {
        loginPage.loginWith("tomsmith", "tester");

        assertTrue(loginPage.getErrorMessage().contains("Your password is invalid!"));

    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
