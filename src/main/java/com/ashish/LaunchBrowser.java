package com.ashish;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class LaunchBrowser {
	WebDriver driver;
	
	public void launch(String browserName) {
		if(browserName.equalsIgnoreCase("chrome")) {
			
			ChromeOptions op = new ChromeOptions();
			op.addArguments("--incognito");
			driver = new ChromeDriver(op);
		}
		if(browserName.equalsIgnoreCase("edge")) {
			EdgeOptions eo = new EdgeOptions();
			eo.addArguments("--incognito");
			driver = new EdgeDriver();
		}
		if(browserName.equalsIgnoreCase("firefox")) {
			FirefoxOptions fo = new FirefoxOptions();
			fo.addArguments("--incognito");
			driver = new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	public void openURL(String url) {
		
		driver.get(url);
		driver.quit();
		
	}

	public static void main(String[] args) {
		LaunchBrowser lb = new LaunchBrowser();
		
		System.out.println("Enter your choise browser - ");
		Scanner sc= new Scanner(System.in);
		String browserName=sc.next();
		lb.launch(browserName);
		lb.openURL("https://www.google.com/");

	}

}
