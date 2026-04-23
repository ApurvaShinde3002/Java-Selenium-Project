package Selenium;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHoldEx {
	
	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://selenium08.blogspot.com/2020/01/click-and-hold.html");
		WebElement elementA=driver.findElement(By.xpath("//li[@name=\"D\"]"));
		
		WebElement elementB=driver.findElement(By.xpath("//li[@name=\"C\"]"));
		
		Actions actions = new Actions(driver);
		
		Action  action = actions.clickAndHold(elementA)
				.moveToElement(elementB)
				.release(elementA)
				.build();
		             
		          action.perform();		          
		
	}

}


