package com.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
	
	WebDriver driver;
	
	public void mouseHoverExample() {
		
		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("--incognito");
		
		driver= new ChromeDriver(ch);
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 1000);");
		
		
		WebElement mouseHover = driver.findElement(By.xpath("//button[@id='mousehover']"));
		
		// Action Class
		Actions a = new Actions(driver);
		a.moveToElement(mouseHover).build().perform();
		
		WebElement top = driver.findElement(By.xpath("//a[contains(text(),'Top')]"));
		//top.click();
		a.moveToElement(top).click().build().perform();
		System.out.println(driver.getCurrentUrl());
		
		a.moveToElement(mouseHover).build().perform();
		
		WebElement reload = driver.findElement(By.xpath("//a[contains(text(),'Reload')]"));
		//reload.click();
		a.moveToElement(reload).click().build().perform();
		System.out.println(driver.getCurrentUrl());
		
		driver.quit();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MouseHover mh = new MouseHover();
		mh.mouseHoverExample();
	}

}
