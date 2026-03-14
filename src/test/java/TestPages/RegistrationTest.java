package TestPages;

import base.BaseTest;
import Pages.Registration_Page;
import org.testng.annotations.Test;

public class RegistrationTest extends BaseTest {

@Test
public void successfulRegistration(){

Registration_Page register = new Registration_Page(driver);

register.registerUser(
"TestingUser",
"newuser@email.com",
"Password12345",
"Password12345");

}

@Test
public void duplicateEmailRegistration(){

Registration_Page register = new Registration_Page(driver);

register.registerUser(
"TestingUser",
"existing@email.com",
"Password12345",
"Password12345");

}

}