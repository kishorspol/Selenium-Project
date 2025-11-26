package com.practice;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomeWorkMultipleWindow {
	
	/*
	 * opon  https://rahulshettyacademy.com/AutomationPractice/ site  ,
	 * open new window
	 * make list of menu and click on  "about us' from menu
	 * 
	*/
	
	
	WebDriver driver;
	
	public void launch() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void handleMultipleWindo() {
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String orignalWindow = driver.getWindowHandle();
		String originalWindowTitle = driver.getTitle();
		System.out.println(originalWindowTitle);
		
		driver.findElement(By.xpath("//button[@id='openwindow']")).click();
		
		Set<String> allWindows = driver.getWindowHandles();
		for(String temp : allWindows)
		{
			System.out.println(temp);
			
			if(!orignalWindow.equalsIgnoreCase(temp)) {
				driver.switchTo().window(temp);
				System.out.println(driver.getTitle());
				
				List<WebElement> elements = driver.findElements(By.xpath("//ul[@class='navbar-nav ml-auto']/li"));
				System.out.println("Names Of elements :-"+ elements.size());
				
				for (WebElement temp1 : elements) {
					
					System.out.println(temp1.getText());
					
				}
				elements.get(3).click();
			}
		}
	}

	public void terminate() {
		driver.quit();
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HomeWorkMultipleWindow hw = new HomeWorkMultipleWindow();
		hw.launch();
		hw.handleMultipleWindo();
		hw.terminate();

	}

}
