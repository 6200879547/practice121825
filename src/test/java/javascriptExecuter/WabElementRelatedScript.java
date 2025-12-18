package javascriptExecuter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WabElementRelatedScript
{

	public static void main(String[] args) throws Exception
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
//		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		
		// Hit url
		
		js.executeScript("window.location='https://practicetestautomation.com/practice-test-login/'");
		
		//To refresh the browser
		
		js.executeScript("history.go(0)");
		
		//To type text in text box
		js.executeScript("document.getElementById('username').value='student'");
		
		js.executeScript("document.getElementById('password').value='Password123'");
		
		
		//To click an a button
		WebElement w1=driver.findElement(By.id("submit"));
		js.executeScript("arguments[0].click();",w1);
		
		
		//To Draw boarder around element 
		
		WebElement w2=driver.findElement(By.linkText("Log out"));
		js.executeScript("arguments[0].style.border='3px solid red';",w2);
		
		
		//To scroll down the webpage by the visiblity of the element
		Thread.sleep(300);
		WebElement w3=driver.findElement(By.linkText("Age calculator"));
		js.executeScript("arguments[0].scrollIntoView();",w3);
		

	}

}
