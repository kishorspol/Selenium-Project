package com.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LanuchBrowser {
	
	WebDriver driver;
	
	public void launchBrowser() {
		
		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("--incognito");
		driver= new ChromeDriver(ch);
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Browser launched succesfully");
		driver.quit();
		
	}
	
	public static void main(String[] args) {
		
		LanuchBrowser lb = new LanuchBrowser();
		lb.launchBrowser();
		
	}

}
