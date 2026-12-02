package com.seleniumpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp() 
    { 
        driver = new ChromeDriver(); 
    }

    @Test
    public void openGoogle() 
    {
        driver.get("https://www.google.com");
        Assert.assertTrue(driver.getTitle().contains("Google"));
        driver.getCurrentUrl();
        driver.getPageSource();
        driver.navigate().to("https://cs50.harvard.edu/sql/");
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
        driver.manage().window().maximize();
        driver.manage().window().minimize();
        driver.manage().window().fullscreen();

        
    }

    @AfterMethod
    public void tearDown() 
    { 
        driver.quit(); 
    }
}