package interview;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleDropdown {

	public static void main(String[] args) {
		WebDriverManager.edgedriver().setup();
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.orangehrm.com/en/contact-sales");
		WebElement coutryDropdown = driver.findElement(By.id("Form_getForm_Country"));
		Select drpCountry = new Select(coutryDropdown);
		//drpCountry.selectByVisibleText("Denmark");
		
		//select option without using select methods
		List<WebElement> allOptions = drpCountry.getOptions();
		for (WebElement e : allOptions)
		{
			if(e.getText().equals("Albania"))
			{
				e.click();
				break;
			}
		}
		
	}

}
