package com.practice;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserNavigation {

	WebDriver driver;

	public void browserNavigate() {

		ChromeOptions ch = new ChromeOptions();
		ch.addArguments("--incognito");
		driver = new ChromeDriver(ch);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.navigate().to("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.navigate().to("https://demoqa.com/automation-practice-form");
		driver.navigate().back();

		System.out.println(driver.getTitle());
		driver.navigate().forward();
		System.out.println(driver.getTitle());

		driver.navigate().refresh();

		driver.quit();

	}

	public static void main(String[] args) {

		BrowserNavigation bn = new BrowserNavigation();
		bn.browserNavigate();

	}

}
