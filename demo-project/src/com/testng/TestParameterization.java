package com.testng;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestParameterization {

    // ================= BROWSER PARAMETER =================

    @Test(description = "Verify application launches on selected browser")
    @Parameters("browser")
    public void launchBrowserTest(@Optional("chrome") String browser) {

        System.out.println("Launching browser: " + browser);

        if (browser.equalsIgnoreCase("chrome")) {
            System.out.println("Chrome browser launched");
        } else if (browser.equalsIgnoreCase("firefox")) {
            System.out.println("Firefox browser launched");
        } else {
            System.out.println("Browser not supported");
        }
    }

    // ================= LOGIN PARAMETERS =================

    @Test(description = "Verify user login with valid credentials")
    @Parameters({"username", "password"})
    public void loginTest(String username, String password) {

        System.out.println("Username passed: " + username);
        System.out.println("Password passed: " + password);

        // Simulated login validation
        if (username.equals("admin") && password.equals("admin123")) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Login Failed");
        }
    }
}