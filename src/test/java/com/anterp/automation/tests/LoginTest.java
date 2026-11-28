package com.anterp.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        // login details
        String url = "https://0001.anterp.net/login";
        String username = "Your username";
        String password = "Your password";

        // open Chrome
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // open the login page and wait 3 seconds
        driver.get(url);
        Thread.sleep(3000);

        // type the username
        driver.findElement(By.id("CredentialUsr")).sendKeys(username);

        // type the password
        driver.findElement(By.id("password-input")).sendKeys(password);

        // click the Sign In button and wait 5 seconds
        driver.findElement(By.xpath("//button[contains(text(),'Sign In')]")).click();
        Thread.sleep(5000);

        // get the link of the page now
        String currentUrl = driver.getCurrentUrl();

        // check the result
        if (currentUrl.contains("/login")) {
            System.out.println("Login failed");
        } else {
            System.out.println("Login successful");
        }

        // close Chrome
        driver.quit();
    }
}