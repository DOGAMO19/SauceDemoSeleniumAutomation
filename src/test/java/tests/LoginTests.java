package tests;

import TestComponents.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {


    @Test
    public void LoginSuccess () {
        loginPage.loginApp("standard_user", "secret_sauce");
    }

    @Test
    public void validateFakeCredentialsErrorMessage(){
        loginPage.loginApp("user","secret_sauce");
        String errorMessage = loginPage.getLoginErrorMessage();
        Assert.assertEquals(errorMessage,"Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void validateNullCredentialsErrorMessage(){
        loginPage.loginApp("","");
        String errorMessage = loginPage.getLoginErrorMessage();
        Assert.assertEquals(errorMessage,"Epic sadface: Username is required");
    }

}
