package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DataPickerDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

	    WebDriver driver=new ChromeDriver();

        driver.get("https://demoqa.com/date-picker");
        driver.findElement(By.id("datePickerMonthYearInput")).click();
        Select year=new Select(driver.findElement(By.className("react-datepicker__year-select")));
        year.selectByVisibleText("2023");
        Select month=new Select(driver.findElement(By.className("react-datepicker__month-select")));
        month.selectByValue("9");
        driver.findElement(By.xpath("//div[@class=\"react-datepicker__day react-datepicker__day--014 react-datepicker__day--weekend\"]")).click();

		Thread.sleep(5000);

	}

}
