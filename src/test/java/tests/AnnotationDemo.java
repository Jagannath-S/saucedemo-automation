package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationDemo {

    @BeforeMethod
    public void setUp() {
        System.out.println("Open browser");
    }

    @Test
    public void testA() {
        System.out.println("Running test A");
    }

    @Test
    public void testB() {
        System.out.println("Running test B");
    }

    @AfterMethod  
    public void tearDown() {
        System.out.println("Close browser");
    }
}