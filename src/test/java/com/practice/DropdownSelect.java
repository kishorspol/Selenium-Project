package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class DropdownSelect {
	
	WebDriver driver;
	
	public void selectDropdownValue() {
		
		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("--incognito");
		
		driver=new ChromeDriver(ch);
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement dropdoenList = driver.findElement(By.xpath("//select[@name='dropdown-class-example']"));
		
		Select s = new Select(dropdoenList);
		
		s.selectByIndex(1);
		
		s.selectByVisibleText("Option2");
		
		s.selectByValue("option3");
		
		driver.quit();
		
		
	}

	public static void main(String[] args) {
		
		DropdownSelect ds = new DropdownSelect();
		ds.selectDropdownValue();
	}

}
