package com.practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleTable {
	
	WebDriver driver;
	
	
	public void launch() {
		
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void handleTable() {
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		List<WebElement> courselist = driver.findElements(By.xpath("//table[@id='product']/tbody/tr/td[2]"));
		
		for(WebElement temp : courselist)
		{
			String course = temp.getText();
			System.out.println(course);
			
			if(course.equalsIgnoreCase("Advanced Selenium Framework Pageobject, TestNG, Maven, Jenkins,C"))
			{
				String price = temp.findElement(By.xpath("following-sibling :: td")).getText();
				System.out.println(price);
				break;
			}
		}
		
	}

	
	public void terminate() {
		
		driver.quit();
		
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HandleTable ht = new HandleTable();
		ht.launch();
		ht.handleTable();
		ht.terminate();

	}

}
