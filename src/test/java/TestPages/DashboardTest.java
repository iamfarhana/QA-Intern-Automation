package TestPages;

import base.BaseTest;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

@Test
public void accessDashboardWithoutLogin(){

driver.get("https://example.com/dashboard");

String currentUrl = driver.getCurrentUrl();

if(currentUrl.contains("login")){
System.out.println("Redirected to Login Page");
}

}

}