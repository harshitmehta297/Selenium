package SelIntroduction;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class SelIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Invoking Browser
		//Chrome - ChromeDriver - Methods
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.thrillophilia.com");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.close();   // Close the window which has opened
		//driver.quit();    // will close all the windows

	}

}
