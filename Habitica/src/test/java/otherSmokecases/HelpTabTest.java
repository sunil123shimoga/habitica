package otherSmokecases;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;

import com_HABIT_crm.basetest.Baseclass;

public class HelpTabTest extends Baseclass {
	WebDriverUtility wlib = new WebDriverUtility();

	@Test
	public void HelpLinkTest() {
		Welcomepage wp = new Welcomepage(driver);
		WebElement Helplink = wp.getHelpLink();
		wlib.mouseMoveToElement(driver, Helplink);
		Helplink.click();
		System.out.println("Help link Clicked");
	}
}
