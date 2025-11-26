package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LocatorExample {
	
	WebDriver driver;
	
	public void locatorEx() {
		
		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("--incognito");
		
		driver= new ChromeDriver(ch);
		
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String pageTitle=driver.getTitle();
		System.out.println(pageTitle);
		
		WebElement username= driver.findElement(By.xpath("//input[contains(@name,'user-name')]"));
		username.sendKeys("standard_user");
		
		WebElement password = driver.findElement(By.cssSelector("#password"));
		password.sendKeys("secret_sauce");
		
		WebElement loginButton = driver.findElement(By.id("login-button"));
		loginButton.click();
		
		String afterLoginTitle = driver.getTitle();
		System.out.println(afterLoginTitle);
		
		driver.quit();
		
		
	}

	public static void main(String[] args) {

		LocatorExample le = new LocatorExample();
		le.locatorEx();

	}

}
