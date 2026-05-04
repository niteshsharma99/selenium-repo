package com.testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionExample1 {

    @Test
    public void verifyTitle() {
        System.out.println("Verifying page title...");
        String expectedTitle = "Facebook";
        String actualTitle = "Facebook";

        Assert.assertEquals(actualTitle, expectedTitle, "Title mismatch!");
        System.out.println("Title verification passed.");
    }

    @Test
    public void verifyStatusCode() {
        System.out.println("Verifying status code...");
        int expectedStatus = 200;
        int actualStatus = 404;

        Assert.assertEquals(actualStatus, expectedStatus, "Status code is incorrect!");
        System.out.println("This line will NOT execute if assertion fails.");
    }

    @Test
    public void verifyCondition() {
        System.out.println("Checking boolean condition...");
        boolean isUserLoggedIn = true;

        Assert.assertTrue(isUserLoggedIn, "User is not logged in!");
        System.out.println("User login condition verified.");
    }

    @Test
    public void verifyFalseCondition() {
        System.out.println("Checking false condition...");
        boolean isPaymentSuccessful = false;

        Assert.assertTrue(isPaymentSuccessful, "Payment failed!");
        System.out.println("This line will NOT execute.");
    }

    @Test
    public void testWithoutAssertion() {
        System.out.println("Test without assertion will always PASS.");
    }
}
