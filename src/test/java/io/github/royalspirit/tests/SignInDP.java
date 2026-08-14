package io.github.royalspirit.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SignInDP {

    @Test(dataProvider = "login-provider")
    public void logIn(String email, String password, boolean success) {
        System.out.println("Log In Credentials: " + "\n" +
                "  Email = " + email + "\n" +
                "  Password = " + password + "\n" +
                "  Successful Log In = " + success + "\n");
    }

    @DataProvider(name = "signin-provider")
    public static Object[][] signInData() {
        Object[][] data = new Object[4][3];

        data[0][0] = "Invalid@example.com";
        data[0][1] = "Invalid123";
        data[0][2] = false;

        data[1][0] = "TestNGTestUser@example.com";
        data[1][1] = "Qq1234567";
        data[1][2] = true;

        data[2][0] = "TestNGTestUserSecond@example.com";
        data[2][1] = "Qq1234567";
        data[2][2] = true;

        data[3][0] = "NotValid@example.com";
        data[3][1] = "NotValid34";
        data[3][2] = false;

        return data;
    }

}
