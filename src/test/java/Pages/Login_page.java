package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_page {

WebDriver driver;

public Login_page(WebDriver driver){
this.driver = driver;
}

By email = By.id("email");
By password = By.id("password");
By loginBtn = By.id("login");

public void loginUser(String e,String p){

driver.findElement(email).sendKeys(e);
driver.findElement(password).sendKeys(p);
driver.findElement(loginBtn).click();

}

}