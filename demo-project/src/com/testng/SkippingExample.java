package com.testng;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SkippingExample {

    boolean isServerUp = false;  // Simulating external condition

    @BeforeMethod
    public void setup() {
        System.out.println("Connecting to application...");
    }

    @Test
    public void loginTest() {
        System.out.println("Executing login test...");
        Assert.assertTrue(true);
    }

    @Test(enabled = false)
    public void paymentTest() {
        System.out.println("Payment feature under development...");
    }

    @Test
    public void reportGenerationTest() {
        System.out.println("Checking if server is up...");

        if (!isServerUp) {
            throw new SkipException("Skipping because server is down");
        }

        System.out.println("Generating report...");
    }

    @Test
    public void logoutTest() {
        System.out.println("Logout successful");
        Assert.assertTrue(true);
    }
}
