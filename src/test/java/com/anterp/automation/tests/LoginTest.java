package com.anterp.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        String url = "https://0001.anterp.net/login";
        String username = "Your username";
        String password = "Your password";

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get(url);
        Thread.sleep(3000);

        driver.findElement(By.id("CredentialUsr")).sendKeys(username);

        driver.findElement(By.id("password-input")).sendKeys(password);

        driver.findElement(By.xpath("//button[contains(text(),'Sign In')]")).click();
        Thread.sleep(5000);

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.contains("/login")) {

            System.out.println("Login failed");

        } else {

            System.out.println("Login successful");
        }

        driver.quit();
    }
}