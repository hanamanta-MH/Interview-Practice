package interview;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleMultipleDropdowns {

	public static void main(String[] args) {
			WebDriverManager.edgedriver().setup();
			WebDriver driver=new EdgeDriver();
			driver.manage().window().maximize();
			
			driver.get("https://www.orangehrm.com/en/contact-sales");
			WebElement coutryDropdown = driver.findElement(By.id("Form_getForm_Country"));
			selectOptionFromDropdown(coutryDropdown,"India");
			WebElement noOfEmpDropdown = driver.findElement(By.id("Form_getForm_NoOfEmployees"));
			selectOptionFromDropdown(noOfEmpDropdown,"51 - 200");

			}
	public static void selectOptionFromDropdown(WebElement ele, String value)
	{
		Select sel = new Select(ele);
		List<WebElement> allOptions = sel.getOptions();
		for(WebElement option:allOptions)
		{
			if(option.getText().equals(value))
			{
				option.click();
				break;
			}
		}
	}

}
