package otherSmokecases;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;

import com_HABIT_crm.basetest.Baseclass;

public class TaskLinkTest extends Baseclass {
	WebDriverUtility wlib = new WebDriverUtility();

	@Test
	public void TasktabTest() {

		Welcomepage wp = new Welcomepage(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement taskLink = wait.until(
		        ExpectedConditions.elementToBeClickable(wp.getTasksLink())
		);

		taskLink.click();

		System.out.println("Add task button clicked");


	}

}
