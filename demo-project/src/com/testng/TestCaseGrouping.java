package com.testng;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestCaseGrouping {

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        System.out.println("Launching browser...");
    }

    // ================= SMOKE TESTS =================
    @Test(groups = {"smoke"}, priority = 1, description = "Verify user can login")
    public void loginTest() {
        System.out.println("Executing Login Test");
    }

    @Test(groups = {"smoke"})
    public void addToCartTest() {
        System.out.println("Executing Add To Cart Test");
    }

    // ================= REGRESSION TESTS =================

    @Test(groups = {"regression"})
    public void paymentTest() {
        System.out.println("Executing Payment Test");
    }

    @Test(groups = {"regression"})
    public void orderHistoryTest() {
        System.out.println("Executing Order History Test");
    }

    // ================= MULTIPLE GROUPS =================

    @Test(groups = {"regression", "sanity"})
    public void logoutTest() {
        System.out.println("Executing Logout Test");
    }
}
