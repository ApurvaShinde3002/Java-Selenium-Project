package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollbarEx {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
         WebDriver driver=new ChromeDriver();
		
		driver.get("https://export.ebay.com/in/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		Thread.sleep(5000);
		js.executeScript("window.scrollBy(0,1000)");
		Thread.sleep(5000);
		
		js.executeScript("window.scrollBy(0,-1000)");
		Thread.sleep(4000);
		
		WebElement element=driver.findElement(By.xpath("(//h2[@class=\"block-three-items-with-image__item-title element--title-color\"])[1]"));
		Thread.sleep(4000);
		js.executeScript("arguments[0].scrollIntoView();",element);
		Thread.sleep(4000);
		
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		Thread.sleep(4000);
		
//		js.executeScript("window.srollBy(500,0)");
//		Thread.sleep(4000);
		
		js.executeScript("window.scrollTo(document.body.scrollHeight,0)");
		
		
	}

}

