package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropExample {
	
	WebDriver driver;
	
	public void dragAndDropExample() {
		
		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("--incognito");
		
		driver= new ChromeDriver(ch);
		
		driver.get("https://demoqa.com/droppable");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		WebElement drag = driver.findElement(By.xpath("//div[@id='draggable']"));
		WebElement drop = driver.findElement(By.xpath("//div[@id='droppable']"));
		
		Actions action = new Actions(driver);
		action.dragAndDrop(drag, drop).build().perform();
		
		driver.quit();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DragAndDropExample dd = new DragAndDropExample();
		dd.dragAndDropExample();

	}

}
