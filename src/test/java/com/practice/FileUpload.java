package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
	
	WebDriver driver;
	
	public void fileUpload() {
		
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demoqa.com/automation-practice-form");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000);");
		driver.findElement(By.xpath("//input[@id='uploadPicture']")).sendKeys("C:\\Users\\Lenovo\\OneDrive\\Desktop\\d.txt");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FileUpload fu = new FileUpload();
		fu.fileUpload();

	}

}
