package TestPages;
import base.BaseTest;
import Pages.Login_page;

import org.testng.annotations.Test;

public class loginTest extends BaseTest {

@Test
public void successfulLogin(){

Login_page login = new Login_page(driver);

login.loginUser(
"user@email.com",
"Password12345");

}

@Test
public void invalidPasswordLogin(){

Login_page login = new Login_page(driver);

login.loginUser(
"user@email.com",
"wrongpassword");

}

}