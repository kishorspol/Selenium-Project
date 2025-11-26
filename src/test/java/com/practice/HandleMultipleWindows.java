package com.practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HandleMultipleWindows {
	
	WebDriver driver;
	
	
	public void launch() {
		
		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("--incognito");
		driver=new ChromeDriver(ch);
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	public void handlMultipleWindows() {
	
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String currentWindowId = driver.getWindowHandle();
		
		String currentWindowTitle=driver.getTitle();
		System.out.println(currentWindowTitle);
		
		driver.findElement(By.xpath("//button[@id='openwindow']")).click();
		Set<String> allWindows = driver.getWindowHandles();
		
		for(String temp : allWindows)
		{
			System.out.println(temp);
			if( !currentWindowId.equalsIgnoreCase(temp)) 
			{
				driver.switchTo().window(temp);
				System.out.println(driver.getTitle());
				
				driver.switchTo().window(currentWindowId);
				System.out.println(driver.getTitle());
				
			}
		}
		
	}
	
	
	public void terminate() {
		driver.quit();
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		HandleMultipleWindows hm = new HandleMultipleWindows();
		hm.launch();
		hm.handlMultipleWindows();
		hm.terminate();

	}

}
