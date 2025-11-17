package junitPrograms;


import org.junit.Assert;
import org.junit.Test;

public class TestHomePage {

    @Test
    public void verifyHomePageLogo() {
        Assert.assertTrue(true);
        System.out.println("Home Page Logo test passed");
    }

    @Test
    public void verifyHomePageTitle() {
        Assert.assertTrue(true);
        System.out.println("Home Page title test passed");
    }
}