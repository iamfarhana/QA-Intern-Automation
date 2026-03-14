package Base_Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.*;

public class BaseTest {

protected WebDriver driver;

@BeforeMethod
public void setup(){

WebDriverManager.chromedriver().setup();
driver = new ChromeDriver();

driver.manage().window().maximize();
driver.get("https://example.com/login");

}

@AfterMethod
public void teardown(){

driver.quit();

}
}