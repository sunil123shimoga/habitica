package otherSmokecases;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;

import com_HABIT_crm.basetest.Baseclass;

public class ShopsMajorTabTest extends Baseclass{
	WebDriverUtility wlib=new WebDriverUtility();
	@Test
	public void ShopsTabTest() {
		Welcomepage wp=new Welcomepage(driver);
		WebElement shopLink = wp.getShopsLink();
		wlib.mouseMoveToElement(driver, shopLink);
		shopLink.click();
		System.out.println("Shop Link Clicked");
		
	}


}
