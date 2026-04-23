package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class DataPickerRegister {
	
	static String ExpYear="2024";
	static String Expmonth="April";
	static String ExpDate="15";
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.findElement(By.id("datepicker1")).click();
		Thread.sleep(2000);
		
		while(true)
		{
			//year 
			String ActYear=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-year\"]")).getText();
			System.out.println(ActYear);
			
			//month
			String ActMonth=driver.findElement(By.xpath("//span[@class=\"ui-datepicker-month\"]")).getText();
	        System.out.println(ActMonth);
	        
	        if(ActYear.equalsIgnoreCase(ExpYear) && (ActMonth).equalsIgnoreCase(Expmonth))
	        {
	        	List <WebElement> Datelist=driver.findElements(By.xpath("//table//tbody//tr/td"));
	        	for(WebElement e:Datelist)
	        	{
	        		String ActDate=e.getText();
	        		if(ActDate.equalsIgnoreCase(ExpDate))
	        		{
	        			e.click();
	        			break;
	        		}
	        	}
	        	break;
	        }
	        else
	        {
	        	driver.findElement(By.xpath("//span[@class=\"ui-icon ui-icon-circle-triangle-w\"]")).click();
	        }

		}
		
	}
	

}
