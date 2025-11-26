package com.practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameExample {
	
	WebDriver driver;
	
	public void launch() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void frameExample() {
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getTitle());
		
		WebElement frame = driver.findElement(By.xpath("//iframe[@id='courses-iframe']"));
		driver.switchTo().frame(frame);
		System.out.println(driver.getTitle());
		
		List<WebElement> itemsinFrame = driver.findElements(By.xpath("//div[@role='region']/following-sibling::div/nav/div/div/div[2]/a "));
		for( WebElement temp : itemsinFrame)
		{
			String values = temp.getText();
			System.out.println(values);
		}
	}
	
	
	public void terminate() {
		
		driver.quit();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FrameExample fe = new FrameExample();
		fe.launch();
		fe.frameExample();
		fe.terminate();

	}

}
