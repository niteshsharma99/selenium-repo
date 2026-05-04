package com.testng;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardAndSoftAssertionExample {

    @Test
    public void hardAssertionExample() {

        System.out.println("Hard Assertion Example Started");

        int expected = 10;
        int actual = 5 + 3;   // 8

        System.out.println("Comparing expected and actual...");
        Assert.assertEquals(actual, expected, "Hard Assertion Failed!");

        // This will NOT execute if assertion fails
        System.out.println("This line will NOT execute if assertion fails");

        System.out.println("Hard Assertion Example Ended");
    }


    @Test
    public void softAssertionExample() {

        System.out.println("Soft Assertion Example Started");

        SoftAssert softAssert = new SoftAssert();

        int expected1 = 10;
        int actual1 = 5 + 3;  // 8

        softAssert.assertEquals(actual1, expected1, "First comparison failed");
        System.out.println("After first soft assertion");

        int expected2 = 7;
        int actual2 = 2 + 5;  // 7

        softAssert.assertEquals(actual2, expected2, "Second comparison failed");
        System.out.println("After second soft assertion");

        // VERY IMPORTANT
        softAssert.assertAll();

        System.out.println("Soft Assertion Example Ended");
    }
}
