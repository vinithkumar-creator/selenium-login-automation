package xpathbyattribute;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Type_1 {
	 public static void main(String[] args) throws InterruptedException {
		// launch the browser
		 WebDriver driver = new ChromeDriver();
		 // maximixe the window 
		 driver.manage().window().maximize();
		 // navigate to demo web shop
		 driver.get("https://demowebshop.tricentis.com/");
		 Thread.sleep(6000);
		 // click on login link
		 driver.findElement(By.linkText("Log in")).click();
		//without entering username and passowrd  click on login button
		 driver.findElement(By.xpath("//input[@value= 'Log in']")).click();
		 Thread.sleep(6000);
		 driver.quit();
		 
		 
	}

}