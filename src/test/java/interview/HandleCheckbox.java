package interview;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleCheckbox {

	public static void main(String[] args) {
		WebDriverManager.edgedriver().setup();
		WebDriver driver=new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		List<WebElement> totalCheckboxes = driver.findElements(By.xpath("//input[@type='checkbox' and contains(@id, 'day')]"));
		System.out.println(totalCheckboxes.size());
		
//1st method to select all checkboxes
//		---------------------------------------------
		/*for(int i =0;i<totalCheckboxes.size();i++)
		{
			totalCheckboxes.get(i).click();
		}*/
		
//2nd method to select all checkboxes
//		------------------------------------------
	  /*for(WebElement checkBox : totalCheckboxes)
		{
			checkBox.click();
		}*/
		
//Select multiple checkboxes by choice
	/*	for (WebElement checkbox:totalCheckboxes)
		{
			String checkboxname = checkbox.getAttribute("id");
			if(checkboxname.equals("monday") || checkboxname.equals("saturday"))
			{
				checkbox.click();
			}
		}*/
		
//Select last 3 checkboxes
		
		//int totalChecks=totalCheckboxes.size();
		/*for (int i=totalCheckboxes.size()-3;i<totalCheckboxes.size();i++)
		{
			totalCheckboxes.get(i).click();
		}*/
		
//Select First 3 checkboxes
		
		for (int i =0; i<totalCheckboxes.size();i++)
		{
			if(i<4)
			{
				totalCheckboxes.get(i).click();
			}
		}
	}

}
