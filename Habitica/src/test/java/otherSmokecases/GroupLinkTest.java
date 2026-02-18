package otherSmokecases;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;

import com_HABIT_crm.basetest.Baseclass;

public class GroupLinkTest extends Baseclass {
	WebDriverUtility wlib = new WebDriverUtility();

	@Test

	public void GrouplinkTest() throws Throwable {
		Welcomepage wp = new Welcomepage(driver);
		WebElement Grouplink = wp.getGroupLink();
		wlib.mouseMoveToElement(driver, Grouplink);
		Grouplink.click();

		System.out.println("Group link Clicked");
	}

}
