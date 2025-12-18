package javascriptExecuter;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserRelatedScript
{
public static void main(String[] args)
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	JavascriptExecutor js=(JavascriptExecutor)driver;
//	driver.get("https://practicetestautomation.com/practice-test-login/");
	
	
	// Hit url
	
	js.executeScript("window.location='https://practicetestautomation.com/practice-test-login/'");
	
	// Get domain name
	
	String s1=js.executeScript("return document.domain;").toString();
	System.out.println(s1);
	
	// Get Title
	
	String s2=js.executeScript("return document.title;").toString();
	System.out.println(s2);
	
	// Get URL
	
	String s3=js.executeScript("return document.URL;").toString();
	System.out.println(s3);
}

}
