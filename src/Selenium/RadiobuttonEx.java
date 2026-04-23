package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadiobuttonEx {
	
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver =new ChromeDriver();
		driver.get("https://demoqa.com/radio-button");
		
		driver.findElement(By.className("form-check-label")).click();		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//label[@class=\"form-check-label\"])[2]")).click();
		
	}
}
