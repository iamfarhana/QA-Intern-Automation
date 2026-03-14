package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Registration_Page {

WebDriver driver;

public Registration_Page(WebDriver driver){
this.driver = driver;
}

By name = By.id("name");
By email = By.id("email");
By password = By.id("password");
By confirmPassword = By.id("confirmPassword");
By registerBtn = By.id("register");

public void registerUser(String n,String e,String p,String cp){

driver.findElement(name).sendKeys(n);
driver.findElement(email).sendKeys(e);
driver.findElement(password).sendKeys(p);
driver.findElement(confirmPassword).sendKeys(cp);

driver.findElement(registerBtn).click();

}

}