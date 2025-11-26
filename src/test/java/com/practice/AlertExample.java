package com.practice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AlertExample {
	
	WebDriver driver;
	
	public void alertExample() throws InterruptedException {
		
		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("--incognito");
		
		driver= new ChromeDriver(ch);
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		WebElement name = driver.findElement(By.xpath("//input[@name='enter-name']"));
		name.sendKeys("Kishor");
		
		Thread.sleep(2000);
		
		driver.findElement(By.id("alertbtn")).click();
		
		Alert a = driver.switchTo().alert();
		String alertText = a.getText();
		System.out.println(alertText);
		
		a.accept();
		
		System.out.println("Clicked on alert");
		
		driver.quit();
		
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		AlertExample ae = new AlertExample();
		ae.alertExample();

	}

}
