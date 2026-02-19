package otherSmokecases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.HABIT.crm.generic.webDriverutility.WebDriverUtility;
import com.HABIT.crm.objectrepositoryUtility.Welcomepage;

import com_HABIT_crm.basetest.Baseclass;

public class PartyTabTest extends Baseclass {
	WebDriverUtility wlib=new WebDriverUtility();

	
		
		@Test(groups = "smokeTest")
		public void clickOnPartyTest() {

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		    WebElement partyLink = wait.until(
		            ExpectedConditions.elementToBeClickable(
		                    By.xpath("//a[@href='/party']")
		            )
		    );

		    partyLink.click();

		    System.out.println("Party Link Clicked Successfully");
		}


		
	}


