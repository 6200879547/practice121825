package javascriptExecuter;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserWindowRelatedScript {

	public static void main(String[] args) throws Exception
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)driver;
//		driver.get("https://practicetestautomation.com/practice-test-login/");
		
		
		// Hit url
		
		js.executeScript("window.location='https://practicetestautomation.com/practice-test-login/'");
		
		//To scrollBy down the webpage by pixel using scrollBy
		js.executeScript("window.scrollBy(0,750)");
		
		//To scrollTo down the webpage by pixel using scrollTo
		
		js.executeScript("window.scrollTo(0,750)");
		//To scroll down the webpage at the bottom of the page. By using scrollBy()
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		//To scroll down the webpage at the top of the page.by using scrollBy()
		
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		
		//To scroll down the webpage at the bottom of the page. By using scrollTo()
		
		Thread.sleep(3000);
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		
		
		//To scroll down the webpage at the top of the page.by using scrollTo()
		
		Thread.sleep(3000);
		js.executeScript("window.scrollTo(0,-document.body.scrollHeight)");
		
		
		//To Zoom page
		
		Thread.sleep(3000);
		js.executeScript("document.body.style.zoom='50%'");
		
		
		//To get the heigth and width of a webpage
		
		Thread.sleep(3000);
		String s3=js.executeScript("return window.innerHeight;").toString();
		System.out.println(s3);
		
		String s4=js.executeScript("return window.innerWidth;").toString();
		System.out.println(s4);
		
		
		
		//To genarte the Alert pop window 
		
		Thread.sleep(3000);
		js.executeScript("alert('Hi i am krishana');");

	}

}
