package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dashboard_page {

    WebDriver driver;

    public Dashboard_page(WebDriver driver){
        this.driver = driver;
    }

    By userEmail = By.id("userEmail");

    public boolean isDashboardVisible(){

        return driver.findElement(userEmail).isDisplayed();
    }
}