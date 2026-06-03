package interview;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BootstrapDropDown {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.edgedriver().setup();
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.hdfcbank.com/");
		Thread.sleep(5000);

		driver.findElement(By.xpath("//div[@class='drp1']//div[@class='dropdown']")).click();
	    List<WebElement> drpOptions = driver.findElements(By.xpath("//ul[@class='dropdown1 dropdown-menu']/li"));
		System.out.println("Total number dropdown options are : "+ drpOptions.size());
		
		for(WebElement options:drpOptions)
		{
			if(options.getText().equals("Loans"));
			{
				options.click();
				break;
			}
		}
	}

}
