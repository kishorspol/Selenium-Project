package com.practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomeWorkHandleTable {
	
	WebDriver driver;
	
	public void launch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void homeWorkHandleTable() {
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		List<WebElement> names = driver.findElements(By.xpath("(//table[@id='product'])[2]/tbody/tr/td[1]"));
		
		for(WebElement temp : names)
		{
			String allNames = temp.getText();
			System.out.println(allNames);
			
			if(allNames.equalsIgnoreCase("Ronaldo")) {
				
				String position = temp.findElement(By.xpath("following-sibling ::td[1]")).getText();
				System.out.println(position);
				
				String city = temp.findElement(By.xpath("following-sibling ::td[2]")).getText();
				System.out.println(city);
				
				String amount = temp.findElement(By.xpath("following-sibling ::td[3]")).getText();
				System.out.println(amount);
				break;
			}
			
			}
		}
		
	
	
	
	public void terminate() {
		
		driver.quit();
		
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HomeWorkHandleTable hh = new HomeWorkHandleTable();
		hh.launch();
		hh.homeWorkHandleTable();
		hh.terminate();

	}

}
