package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecurePage extends BasePage {

    private By flashMessage = By.id("flash");

    public SecurePage(WebDriver driver) {
        super(driver);
    }

    public String getFlashMessage() {
        return getText(flashMessage);
    }


}
