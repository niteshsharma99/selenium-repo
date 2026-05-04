package com.testng;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class PriorityExampleTest {

    @BeforeClass
    public void setup() {
        System.out.println("Launching application...");
    }

    @Test(priority = 1)
    public void loginTest() {
        System.out.println("Login successful");
        Assert.assertTrue(true);
    }

    @Test(priority = 2, dependsOnMethods = "loginTest")
    public void dashboardTest() {
        System.out.println("Dashboard loaded");
        Assert.assertTrue(true);
    }

    @Test(priority = 3)
    public void logoutTest() {
        System.out.println("Logout successful");
        Assert.assertTrue(true);
    }
}