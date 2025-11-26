package com.practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicDropDown {
	
	WebDriver driver;
	
	public void launch() {
		
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void dynamicWebDropDown(String country) {
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.xpath("//input[@id='autosuggest']")).sendKeys("chi");
		
		List<WebElement> countries = driver.findElements(By.xpath("//li[@role='presentation']"));
		for(WebElement temp:countries)
		{
			String countryList = temp.getText();
			System.out.println(countryList);
			
			if(countryList.equalsIgnoreCase(country))
			{
				temp.click();
				break;
			}
		}
		
	}
	
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		DynamicDropDown dd = new DynamicDropDown();
		dd.launch();
		dd.dynamicWebDropDown("china");

	}

}
