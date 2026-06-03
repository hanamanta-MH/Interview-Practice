package interview;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class IsEnabledDisplayedSelected {

	public static void main(String[] args) {
		WebDriverManager.edgedriver().setup();
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://admin-demo.nopcommerce.com");
		WebElement RememberMe = driver.findElement(By.xpath("//input[@id='RememberMe']"));
		
		System.out.println("The RememberMe checkbox is selected :"+ RememberMe.isSelected());
		System.out.println("The RememberMe checkbox is Enabled :"+ RememberMe.isEnabled());
		System.out.println("The RememberMe checkbox is Displayed :"+ RememberMe.isDisplayed());
		System.out.println("------------------------------------------------------------");
		
		RememberMe.click();
		
		System.out.println("The RememberMe checkbox is selected :"+ RememberMe.isSelected());
		System.out.println("The RememberMe checkbox is Enabled :"+ RememberMe.isEnabled());
		System.out.println("The RememberMe checkbox is Displayed :"+ RememberMe.isDisplayed());	
		
		driver.quit();


	}

}
