package interview;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Navigations {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.edgedriver().setup();
		//WebDriver driver=new EdgeDriver();
		RemoteWebDriver driver=new EdgeDriver();

		driver.manage().window().maximize();
		
		driver.get("https://www.snapdeal.com");
		driver.navigate().to("https://www.amazon.com");
		
		System.out.println(driver.getTitle());
		
		driver.navigate().back();
		System.out.println(driver.getTitle());
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.navigate().refresh();


	}

}
