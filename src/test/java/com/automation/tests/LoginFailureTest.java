package com.automation.tests;

import com.automation.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginFailureTest extends BaseTest {

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        String mismatch = "Epic sadface: Username and password do not match any user in this service";
        return new Object[][]{
                {"invalid_user", "secret_sauce", mismatch},
                {"standard_user", "wrong_password", mismatch},
                {"invalid_user", "wrong_password", mismatch},
                {"", "", "Epic sadface: Username is required"},
                {"standard_user", "", "Epic sadface: Password is required"},
                {"", "secret_sauce", "Epic sadface: Username is required"},
        };
    }

    @Test(dataProvider = "invalidCredentials", description = "Invalid / empty credentials show the exact error")
    public void invalidLoginShowsError(String user, String pass, String expectedError) {
        loginPage.loginExpectingFailure(user, pass);
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should be displayed");
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError);
        Assert.assertFalse(loginPage.getCurrentUrl().contains("inventory"), "Must stay on the login page");
    }

    @Test(description = "Locked-out user cannot log in")
    public void lockedOutUserIsRejected() {
        loginPage.loginExpectingFailure("locked_out_user", validPassword());
        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out.");
        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "Login form should still be shown");
    }
}
