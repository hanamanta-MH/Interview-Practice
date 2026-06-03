package interview;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WindowHandles {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://opensource-demo.orangehrmlive.com");
		
		//getwindowHandle()
		/*String window = driver.getWindowHandle();
		System.out.println(window);*/
        
		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']"));
		
		Set<String> windows = driver.getWindowHandles();
		
		/*Iterator<String> it = windows.iterator();
		String parentWindowID = it.next();
		String childWindowID = it.next();
		System.out.println("Parent window id :"+parentWindowID);
		System.out.println("Child window id :"+childWindowID);*/

		List<String> windowsList = new ArrayList(windows);   //converting Set to List
		
		for(String str : windowsList)
		{
			String title = driver.switchTo().window(str).getTitle();
			System.out.println(title);
			if(title.equals("OrangeHRM"))
			{
				driver.close();
			}
		}
	}

}
