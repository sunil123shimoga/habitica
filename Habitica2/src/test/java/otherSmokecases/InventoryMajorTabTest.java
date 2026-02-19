package otherSmokecases;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;

import com_HABIT_crm.basetest.Baseclass;

public class InventoryMajorTabTest extends Baseclass {
	WebDriverUtility wlib=new WebDriverUtility();

 @Test
 public void InventoryTabTest() throws Throwable {
	 
	 Welcomepage wp = new Welcomepage(driver);
	 WebElement Inventorylink = wp.getInventoryLink();
		wlib.mouseMoveToElement(driver, Inventorylink);
		Inventorylink.click();
	   System.out.println("Inventory link clicked");
 }
}
