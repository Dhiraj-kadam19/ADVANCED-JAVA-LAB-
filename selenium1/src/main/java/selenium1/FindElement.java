package selenium1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class FindElement {

	public static void main(String[] args) {

		WebDriver  driver =new EdgeDriver(); 
		
		driver.get("https:www.google.com");
		
	WebElement ele=	driver.findElement(By.name("q"));
	ele.sendKeys("Dhiraj Kadam"+Keys.ENTER);
  
	driver.findElement(By.name("btnk")).click();
	 
	}

}
