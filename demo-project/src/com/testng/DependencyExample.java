package com.testng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyExample {

    @Test
    public void startServer() {
        System.out.println("Server Started");
    }

    @Test(dependsOnMethods = "startServer")
    public void initializeData() {
        System.out.println("Data Initialized");
    }

    @Test(dependsOnMethods = "initializeData")
    public void processData() {
        System.out.println("Processing Data");
        Assert.assertTrue(false);  
    }

    @Test(dependsOnMethods = "processData" , alwaysRun = true)
    public void stopServer() {
        System.out.println("Server Stopped");
    }
}
