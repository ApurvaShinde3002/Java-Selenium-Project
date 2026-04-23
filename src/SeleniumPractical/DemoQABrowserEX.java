package SeleniumPractical;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQABrowserEX {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.findElement(By.id("tabButton")).click();
		Thread.sleep(2000);
		
		Set<String> ids =driver.getWindowHandles();
		Iterator <String> it=ids.iterator();
		String parentid=it.next();
		String childid=it.next();
		
		driver.switchTo().window(childid);
		String text = driver.findElement(By.id("sampleHeading")).getText();
        System.out.println(text);
		Thread.sleep(2000);
		driver.switchTo().window(parentid);
		driver.findElement(By.id("windowButton")).click();
		Thread.sleep(4000);
		driver.switchTo().window(childid);
		Thread.sleep(4000);
		String text1 = driver.findElement(By.id("sampleHeading")).getText();
		System.out.println(text1);
		Thread.sleep(2000);
		
		driver.switchTo().window(parentid);
		driver.findElement(By.id("messageWindowButton")).click();
		Thread.sleep(4000);
		driver.switchTo().window(childid);
		Thread.sleep(4000);
	
		System.out.println("New Window Message");
		Thread.sleep(2000);
		
		driver.quit();
		
	}

}
