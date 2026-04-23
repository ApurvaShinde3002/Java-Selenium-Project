package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataPickerGuruWebsite {
	
	public static void main(String[] arg) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/");
		WebElement dateBox = driver.findElement(By.xpath("//input[@name='bdaytime']"));
		//fill date as mm/dd/yyy as 09/25/2013
		dateBox.click();
		
		dateBox.sendKeys("16022000");
		//press tab to shift focus to time filed
		Thread.sleep(3000);
		dateBox.sendKeys(Keys.TAB);
		//Fill time as 03:15 PM
		dateBox.sendKeys("0245");
	}

}
